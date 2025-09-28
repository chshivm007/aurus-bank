package com.aurusbank.userservice.user_service.Repository;

import com.aurusbank.userservice.user_service.DTO.BankUserDTO;
import com.aurusbank.userservice.user_service.Entity.BankUser;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserServiceRepository extends CrudRepository<BankUser, Long> {
    Optional<BankUser> findByAccountNumber(Long accountNumber);
}
