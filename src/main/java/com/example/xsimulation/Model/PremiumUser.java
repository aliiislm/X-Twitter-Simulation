package com.example.xsimulation.Model;

import java.util.Date;

public class PremiumUser extends User{

    private int price;
    public PremiumUser(String firstName, String lastName, String phoneNumber, String username, Date
            birthDate, String password, String email) {

        super(firstName, lastName, phoneNumber, username, birthDate, password, email);
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
