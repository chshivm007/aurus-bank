package com.aurusbank.userservice.user_service.Service;

import com.aurusbank.userservice.user_service.DTO.BankUserDTO;
import com.aurusbank.userservice.user_service.Exception.BankingException;

import java.util.List;

public interface UserService {
    public Long registerUser(BankUserDTO user);
    public BankUserDTO getUserDetails(Long accountNumber) throws BankingException;
    public String loginUser(BankUserDTO password) throws BankingException;
    public List<BankUserDTO> getAllUsers();
}
