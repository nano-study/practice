package org.example.Head03_OOP.example06_2;

import org.example.Head03_OOP.example06_2.Payment;

public class AccountTransferPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("계좌이체로 " + amount + "원 결제 완료.");
    }
}