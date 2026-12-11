package com.example.xsimulation.Model;

public class Admin extends Account {

    private static Admin adminInstance;

    private Admin() {

        super("Ali", "Salimi", "12345678900",
                "AliTheAdmin_1234", null,"imTheAdmin112233",
                "AliTheAdmin@gmail.com" );
        super.setId(1);
    }

    public static Admin getAdminInstance() {

        if (adminInstance == null) {
            adminInstance = new Admin();
        }
        return adminInstance;
    }
}
