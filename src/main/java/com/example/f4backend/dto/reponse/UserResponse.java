package com.example.f4backend.dto.reponse;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    String id;
    String username;
    String password;
    String fullName;
    String email;
    String phone;
    String address;
    String profilePicture;
    String userNumber;
    LocalDate dob;
    LocalDate createdDate;
    boolean isLocked;
}