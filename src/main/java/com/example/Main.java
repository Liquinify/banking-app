package com.example;

public class Main {
    public static void main(String[] args) {
        UserSession userSession = new UserSession();
        Auth auth = new Auth(userSession);
        Menus menus = new Menus(userSession, auth);

        menus.run();
    }
}
