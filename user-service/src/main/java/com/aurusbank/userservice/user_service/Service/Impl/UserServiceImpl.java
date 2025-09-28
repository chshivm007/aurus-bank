package com.aurusbank.userservice.user_service.Service.Impl;

import com.aurusbank.userservice.user_service.Constants.BankConstants;
import com.aurusbank.userservice.user_service.DTO.BankUserDTO;
import com.aurusbank.userservice.user_service.Entity.BankUser;
import com.aurusbank.userservice.user_service.Exception.BankingException;
import com.aurusbank.userservice.user_service.Repository.UserServiceRepository;
import com.aurusbank.userservice.user_service.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserServiceRepository userServiceRepository;

    @Override
    public Long registerUser(BankUserDTO user) {
        BankUser bankUser = userServiceRepository.save(user.toEntity());
        return bankUser.getAccountNumber();
    }

    @Override
    public BankUserDTO getUserDetails(Long accountNumber) throws BankingException {
        Optional<BankUser> bankUser = userServiceRepository.findByAccountNumber(accountNumber);
        if (bankUser.isPresent()) return new BankUserDTO(bankUser.get());
        throw new BankingException(BankConstants.USER_NOT_FOUND_WITH_ID + accountNumber);
    }

    @Override
    public String loginUser(BankUserDTO bankUserDTO) throws BankingException {
        Optional<BankUser> bankUser = userServiceRepository.findByAccountNumber(bankUserDTO.getAccountNumber());
        if (bankUser.isPresent() && bankUser.get().getPassword().equals(bankUserDTO.getPassword())) {
            return BankConstants.LOGIN_SUCCESSFUL;
        }
        throw new BankingException(BankConstants.LOGIN_FAILED_WITH_ID + bankUserDTO.getAccountNumber());
    }

    @Override
    public List<BankUserDTO> getAllUsers() {
        Iterable<BankUser> bankUserIterable = userServiceRepository.findAll();
        List<BankUserDTO> bankUserDTOList = new java.util.ArrayList<>();
        while (bankUserIterable.iterator().hasNext()) {
            BankUser bankUser = bankUserIterable.iterator().next();
            bankUserDTOList.add(new BankUserDTO(bankUser));
        }
        return bankUserDTOList;
    }
}
