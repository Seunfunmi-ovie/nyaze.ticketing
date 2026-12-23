package ng.nyaze.ticketing.dtos.responses;

import lombok.Data;
import ng.nyaze.ticketing.data.models.Role;

import java.util.UUID;
@Data
public class RegisterUserResponse {
    private UUID id;
    private String name;
    private String email;
    private Role role;
    private java.time.LocalDateTime createdAt;
    private String message;
}
