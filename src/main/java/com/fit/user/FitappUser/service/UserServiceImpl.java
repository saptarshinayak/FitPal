package com.fit.user.FitappUser.service;

import com.fit.user.FitappUser.dto.UserResponse;
import com.fit.user.FitappUser.model.User;
import com.fit.user.FitappUser.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
    private final UserRepo userRepo;

    @Override
    public Boolean registerUser(User user) {
        if(userRepo.existsByEmail(user.getEmail())){
            return false;
        }
        else{
            userRepo.save(user);
            return true;
        }
    }

    @Override
    public List<UserResponse> getAllUser() {
        return userRepo.findAll()
                .stream()
                .map(u -> {
                    UserResponse res = new UserResponse();
                    res.setEmail(u.getEmail());
                    res.setFirstname(u.getFirstName());
                    res.setLastName(u.getLastName());
                    res.setCreatedAt(u.getCreatedAt());
                    return res;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Boolean deleteMyAccount(String email, String password, String confirmation) {
        Optional<User> userOptional = userRepo.findByEmail(email);

        if (userOptional.isEmpty()) {
            return false;
        }

        User user = userOptional.get();
        if(user.isDeleted())return false;

        if (!user.getPassword().equals(password)) {
            return false;
        }

        if (!"Delete".equals(confirmation)) {
            return false;
        }

        user.setDeleted(true);
        userRepo.save(user);
        return true;
    }

}
