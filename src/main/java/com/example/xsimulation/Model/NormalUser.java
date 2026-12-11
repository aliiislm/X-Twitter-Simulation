package com.example.xsimulation.Model;

import java.sql.Date;

public class NormalUser extends User{

    public NormalUser(String firstName, String lastName, String phoneNumber,
                      String username, Date birthDate, String password, String email) {

        super(firstName, lastName, phoneNumber, username, birthDate, password, email);
        super.setUserSign(null);
    }
}
