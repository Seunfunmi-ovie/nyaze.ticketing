package ng.nyaze.ticketing.services;

import lombok.RequiredArgsConstructor;
import ng.nyaze.ticketing.data.models.User;
import ng.nyaze.ticketing.data.repositories.UserRepository;
import ng.nyaze.ticketing.dtos.requests.LoginUserRequest;
import ng.nyaze.ticketing.dtos.responses.LoginUserResponse;
import ng.nyaze.ticketing.exceptions.InvalidCredentialsException;
import ng.nyaze.ticketing.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginUserServiceImpl implements LoginUserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public LoginUserResponse loginUser(LoginUserRequest request) {
        String email = request.getEmail().trim().toLowerCase();

        // Same vague error whether the email or the password is wrong
        User user = userRepository.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        LoginUserResponse response = new LoginUserResponse();
        response.setAccessToken(jwtService.generateToken(user));
        response.setTokenType("Bearer");
        response.setExpiresInSeconds(jwtService.getExpirationSeconds());
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setName(user.getName());
        response.setRole(user.getRole());
        return response;
    }
}