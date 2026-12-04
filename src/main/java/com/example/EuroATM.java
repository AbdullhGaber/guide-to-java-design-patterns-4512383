package com.example;

import com.example.WithdrawalRequest.Currency;

public class EuroATM extends ATM {
    
    public EuroATM(ATM successor) {
        super(successor);
    }

    @Override
    public void dispense(WithdrawalRequest request) {
        if(request.getCurrency() == Currency.EUR){
            System.out.println("Dispensing euro €" + request.getAmount());
        }else if(successor != null){
            successor.dispense(request);
        }
    }
}
