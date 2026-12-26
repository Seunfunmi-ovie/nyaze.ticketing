package ng.nyaze.ticketing.dtos.responses;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import lombok.Data;
import ng.nyaze.ticketing.data.models.Role;

import java.util.UUID;
@Data
public class LoginUserResponse {
   private String accessToken;
   private String tokenType;
   private long expiresInSeconds;
   private UUID id;

   private String email;
   private  String name;
   private Role role;
}
