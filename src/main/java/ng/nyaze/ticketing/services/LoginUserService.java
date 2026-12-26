package ng.nyaze.ticketing.services;

import ng.nyaze.ticketing.dtos.requests.LoginUserRequest;
import ng.nyaze.ticketing.dtos.responses.LoginUserResponse;

public interface LoginUserService {

    LoginUserResponse loginUser(LoginUserRequest request);
}