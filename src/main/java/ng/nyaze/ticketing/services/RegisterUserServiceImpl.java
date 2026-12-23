
package ng.nyaze.ticketing.services;

import lombok.RequiredArgsConstructor;
import ng.nyaze.ticketing.data.models.Role;
import ng.nyaze.ticketing.data.models.User;
import ng.nyaze.ticketing.data.repositories.UserRepository;
import ng.nyaze.ticketing.dtos.requests.RegisterUserRequest;
import ng.nyaze.ticketing.dtos.responses.RegisterUserResponse;
import ng.nyaze.ticketing.exceptions.EmailAlreadyRegisteredException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterUserServiceImpl implements RegisterUserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public RegisterUserResponse registerUser(RegisterUserRequest request) {
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyRegisteredException(email);
        }

        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ATTENDEE);

        User saved;
        try {
            saved = userRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException e) {
            // two people registered the same email at the same moment
            throw new EmailAlreadyRegisteredException(email);
        }

        RegisterUserResponse response = new RegisterUserResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setRole(saved.getRole());
        response.setCreatedAt(saved.getCreatedAt());
        response.setMessage("Welcome to Nyaze Ticketing! Your account has been successfully created.");
        return response;
    }
}