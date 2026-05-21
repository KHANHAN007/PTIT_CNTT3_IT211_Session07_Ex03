package com.ex03.service;

import com.ex03.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công: " + amount;
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp){
        return "Transferring $" + amount + " to " + toUser;
    }

    public String getBalance(){
        return "Your balance is $1000";
    }
}
