package com.example;

public abstract class ATM {
    protected  final ATM successor;

    public ATM(ATM successor) {
        this.successor = successor;
    }
    public abstract void dispense(WithdrawalRequest request);

}
