package com.example;

import com.example.WithdrawalRequest.Currency;

public class UsDollarATM extends ATM {

    public UsDollarATM(ATM successor) {
        super(successor);
    }

    @Override
    public void dispense(WithdrawalRequest request) {
        if(request.getCurrency() == Currency.USD){
            System.out.println("Dispensing $" + request.getAmount());
        }else if(successor != null){
            successor.dispense(request);
        }
    }


}
