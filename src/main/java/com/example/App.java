package com.example;

public class App {

    public static void main(String[] args) {
        var request = new WithdrawalRequest(20, WithdrawalRequest.Currency.USD);
        var atm = buildChain();
        atm.dispense(request);
    }

    public static ATM buildChain(){
        EuroATM euroATM = new EuroATM(null);
        ATM atm = new UsDollarATM(euroATM);
        return atm;
    }

}
