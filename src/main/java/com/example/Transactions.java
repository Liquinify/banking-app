package com.example;

public class Transactions {
    private final UserSession userSession;
    
    public Transactions(UserSession userSession) {
        this.userSession = userSession;
    }
        
    public void depositMoney(int balance) {}
    public void withrawMoney(int balance) {}
}
