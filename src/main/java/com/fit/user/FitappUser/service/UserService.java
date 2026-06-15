package com.fit.user.FitappUser.service;

import com.fit.user.FitappUser.dto.UserResponse;
import com.fit.user.FitappUser.model.User;

import java.util.List;

public interface UserService {
    Boolean registerUser(User user);
    List<UserResponse> getAllUser();
    Boolean deleteMyAccount(String email, String password, String confirmation);
}
