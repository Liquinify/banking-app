package com.example.banking;

import com.example.banking.auth.Auth;
import com.example.banking.repository.UserRepository;
import com.example.banking.service.Transactions;
import com.example.banking.session.UserSession;
import com.example.banking.ui.Menus;

public class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        UserSession userSession = new UserSession();
        Auth auth = new Auth(userRepository, userSession);
        Transactions transactions = new Transactions(userRepository, userSession);
        Menus menus = new Menus(userSession, auth, transactions);

        menus.run();
    }
}
