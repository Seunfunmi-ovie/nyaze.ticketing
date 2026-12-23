package ng.nyaze.ticketing.services;

import ng.nyaze.ticketing.dtos.requests.RegisterUserRequest;
import ng.nyaze.ticketing.dtos.responses.LoginUserResponse;
import ng.nyaze.ticketing.dtos.responses.LogoutUserResponse;
import ng.nyaze.ticketing.dtos.responses.RegisterUserResponse;

public interface RegisterUserService {
    RegisterUserResponse registerUser(RegisterUserRequest request);
//    LogoutUserResponse logoutUser(String email);
//    LoginUserResponse loginUser(String email, String password);
}
