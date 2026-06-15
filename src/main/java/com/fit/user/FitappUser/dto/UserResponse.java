package com.fit.user.FitappUser.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class UserResponse {
    private String email;
    private String firstname;
    private String lastName;
    private LocalDateTime createdAt;
}
