package com.example.xsimulation.Model;

import java.sql.Date;

public class GoldPremium extends PremiumUser{

    private final static int tokensPerPost = 5;

    public GoldPremium(String firstName, String lastName, String phoneNumber, String username, Date birthDate, String password, String email) {
        super(firstName, lastName, phoneNumber, username, birthDate, password, email);
        super.setPrice(19);
    }

    public static int getTokensPerPost(){
        return tokensPerPost;
    }
}
