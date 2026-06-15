package com.fit.user.FitappUser.controller;

import com.fit.user.FitappUser.dto.DeleteAccountRequest;
import com.fit.user.FitappUser.dto.UserResponse;
import com.fit.user.FitappUser.model.User;
import com.fit.user.FitappUser.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/USER/api")
@RestController
@RequiredArgsConstructor
public class UserController {
    //create, get, update, delete
    private final UserService userService;

    @PostMapping("/register")
    private ResponseEntity<String> registerUser(@RequestBody User user){
        Boolean c=userService.registerUser(user);
        if(c)
            return new ResponseEntity<>("User registered successfully...", HttpStatus.ACCEPTED);
        else
            return new ResponseEntity<>("User already exists with the given email...", HttpStatus.ALREADY_REPORTED);
    }

    @GetMapping("/getAllUsers")
    private ResponseEntity<List<UserResponse>> getAllUsers(){
        List<UserResponse> users = userService.getAllUser();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @DeleteMapping("/deleteProfile")
    private ResponseEntity<String> deleteMyAccount(@RequestBody DeleteAccountRequest request){
        Boolean success = userService.deleteMyAccount(request.getEmail(), request.getPassword(), request.getConfirmation());
        if(success)
            return new ResponseEntity<>("Account deleted successfully...", HttpStatus.OK);
        else
            return new ResponseEntity<>("Invalid email, password, or confirmation. Account deletion failed...", HttpStatus.BAD_REQUEST);
    }
}
