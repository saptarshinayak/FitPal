package com.fit.user.FitappUser.dto;

import lombok.Data;

@Data
public class DeleteAccountRequest {
    private String email;
    private String password;
    private String confirmation;
}
