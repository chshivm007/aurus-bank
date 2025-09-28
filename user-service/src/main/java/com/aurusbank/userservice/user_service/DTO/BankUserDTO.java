package com.aurusbank.userservice.user_service.DTO;
import com.aurusbank.userservice.user_service.Entity.BankUser;

public class BankUserDTO {
    private Long accountNumber;
    private String username;
    private String phoneNumber;
    private String password;

    public BankUserDTO() {}

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public BankUserDTO(BankUser bankUser) {
        this.setAccountNumber(bankUser.getAccountNumber());
        this.setUsername(bankUser.getUsername());
        this.setPassword(bankUser.getPassword());
        this.setPhoneNumber(bankUser.getPhoneNumber());
    }

    public BankUser toEntity() {
        BankUser bankUser = new BankUser();
        bankUser.setUsername(this.username);
        bankUser.setPassword(this.password);
        bankUser.setPhoneNumber(this.phoneNumber);
        // Do NOT set accountNumber or version for new users
        return bankUser;
    }
}
