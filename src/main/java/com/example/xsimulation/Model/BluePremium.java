package com.example.xsimulation.Model;

import java.sql.Date;

public class BluePremium extends PremiumUser{
    public BluePremium(String firstName, String lastName, String phoneNumber,
                       String username, Date birthDate,
                       String password, String email) {

        super(firstName, lastName, phoneNumber, username, birthDate, password, email);
        super.setPrice(9);
    }
}
