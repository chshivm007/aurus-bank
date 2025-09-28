package com.aurusbank.userservice.user_service.controller;

import com.aurusbank.userservice.user_service.Constants.BankConstants;
import com.aurusbank.userservice.user_service.DTO.BankUserDTO;
import com.aurusbank.userservice.user_service.Exception.BankingException;
import com.aurusbank.userservice.user_service.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserServiceController {

    @Autowired
    UserService userService;

    @GetMapping("/api-test")
    public String test() {
        return BankConstants.WELCOME_MESSAGE;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody BankUserDTO user) {
        Long userId = userService.registerUser(user);
        if (userId != null) return new ResponseEntity<>("User registered successfully with ID: " + userId, HttpStatusCode.valueOf(201));
        return new ResponseEntity<>(BankConstants.USER_REGISTRATION_FAILED, HttpStatusCode.valueOf(400));
    }

    @GetMapping("/all")
    public ResponseEntity<List<BankUserDTO>> getAllUsers() {
        List<BankUserDTO> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatusCode.valueOf(200));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<BankUserDTO> getUserDetails(@PathVariable Long userId) throws BankingException {
        userService.getUserDetails(userId);
        BankUserDTO dto = userService.getUserDetails(userId);
        if (dto != null) return new ResponseEntity<>(dto, HttpStatusCode.valueOf(200));
        return new ResponseEntity<>(null, HttpStatusCode.valueOf(404));
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody BankUserDTO userDTO) throws BankingException {
        String response = userService.loginUser(userDTO);
        if (response.equals(BankConstants.LOGIN_SUCCESSFUL)) return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(401));
    }
}
