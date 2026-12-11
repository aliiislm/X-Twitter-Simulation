package com.example.xsimulation.server.repository;

import com.example.xsimulation.Model.BluePremium;
import com.example.xsimulation.Model.GoldPremium;
import com.example.xsimulation.Model.NormalUser;
import com.example.xsimulation.Model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository implements IRepository<User> {

    private String username;
    private String password;
    private String URL;
    private Connection connection;

    private static UserRepository userRepository;

    public static UserRepository getInstance() {
        if(userRepository == null){
            try
            {
                userRepository = new UserRepository();
            } catch (SQLException e) {
                throw  new RuntimeException(e);
            }
        }
        return userRepository;
    }

    private UserRepository() throws SQLException {
        this.URL = "jdbc:mysql://localhost/x_simulation";
        this.username = "root";
        this.password = "aliii86slm";
        this.connection = DriverManager.getConnection(URL, username, password);
    }


    @Override
    public boolean add(User entity) {

        try {
            String insertCmd = "INSERT INTO users (firstName, lastName, username, password, phoneNumber, email, birthdate, signUpDate) VALUES(?, ?, ?, ?, ? ,? ,? ,?)";
            PreparedStatement statement = connection.prepareStatement(insertCmd);
            statement.setString(1, entity.getFirstName());
            statement.setString(2, entity.getLastName());
            statement.setString(3, entity.getUsername());
            statement.setString(4, entity.getPassword());
            statement.setString(5, entity.getPhoneNumber());
            statement.setString(6, entity.getEmail());
            statement.setDate(7, entity.getBirthDate());
            statement.setDate(8, entity.getEntranceDate());
            statement.execute();
        } catch (SQLException exception) {
            return false;
        }
        return true;
    }

    @Override
    public boolean delete(int id) {
        try {
            String deleteCmd = "DELETE FROM users WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(deleteCmd);
            statement.setInt(1, id);
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean update(int id, User entity) {
        try {
            String updateCmd = "UPDATE users SET firstName=?, lastName=?, username=?, password=?, phoneNumber=?, email=?, birthdate=?, signUpDate=? WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(updateCmd);
            statement.setString(1, entity.getFirstName());
            statement.setString(2, entity.getLastName());
            statement.setString(3, entity.getUsername());
            statement.setString(4, entity.getPassword());
            statement.setString(5, entity.getPhoneNumber());
            statement.setString(6, entity.getEmail());
            statement.setDate(7, entity.getBirthDate());
            statement.setDate(8, entity.getEntranceDate());
            statement.setInt(9, id);
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<User>();
        User user;
        try {
            String findAllCmd = "SELECT * FROM users";
            PreparedStatement statement = connection.prepareStatement(findAllCmd);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                if (resultSet.getString("accountType").equals("NORMAL")) {
                    int id = resultSet.getInt("id");
                    String firstName = resultSet.getString("firstName");
                    String lastName = resultSet.getString("lastName");
                    String username = resultSet.getString("username");
                    String password = resultSet.getString("password");
                    String phoneNumber = resultSet.getString("phoneNumber");
                    String email = resultSet.getString("email");
                    Date birthDate = resultSet.getDate("birthDate");
                    Date entranceDate = resultSet.getDate("signUpDate");
                    user = new NormalUser(firstName, lastName, phoneNumber, username, birthDate, password, email);
                    user.setId(id);
                    user.setEntranceDate(entranceDate);
                    users.add(user);
                } else if (resultSet.getString("accountType").equals("BLUE")) {
                    int id = resultSet.getInt("id");
                    String firstName = resultSet.getString("firstName");
                    String lastName = resultSet.getString("lastName");
                    String username = resultSet.getString("username");
                    String password = resultSet.getString("password");
                    String phoneNumber = resultSet.getString("phoneNumber");
                    String email = resultSet.getString("email");
                    Date birthDate = resultSet.getDate("birthDate");
                    Date entranceDate = resultSet.getDate("signUpDate");
                    user = new BluePremium(firstName, lastName, phoneNumber, username, birthDate, password, email);
                    user.setId(id);
                    user.setEntranceDate(entranceDate);
                    users.add(user);
                } else {
                    int id = resultSet.getInt("id");
                    String firstName = resultSet.getString("firstName");
                    String lastName = resultSet.getString("lastName");
                    String username = resultSet.getString("username");
                    String password = resultSet.getString("password");
                    String phoneNumber = resultSet.getString("phoneNumber");
                    String email = resultSet.getString("email");
                    Date birthDate = resultSet.getDate("birthDate");
                    Date entranceDate = resultSet.getDate("signUpDate");
                    user = new GoldPremium(firstName, lastName, phoneNumber, username, birthDate, password, email);
                    user.setId(id);
                    user.setEntranceDate(entranceDate);
                    users.add(user);
                }
            }
        } catch (SQLException e) {
            return null;
        }
        return users;
    }

    @Override
    public User findById(int id){
        User user;
        try {
            String findUserCmd = "SELECT * FROM users WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(findUserCmd);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (!resultSet.next()) {
                return null;
            }
            if(resultSet.getString("accountType").equals("NORMAL")){
                String firstName = resultSet.getString("firstName");
                String lastName = resultSet.getString("lastName");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                String phoneNumber = resultSet.getString("phoneNumber");
                String email = resultSet.getString("email");
                Date birthDate = resultSet.getDate("birthDate");
                Date entranceDate = resultSet.getDate("signUpDate");
                user = new NormalUser(firstName, lastName, phoneNumber, username, birthDate, password, email);
                user.setId(id);
                user.setEntranceDate(entranceDate);
                return user;
            } else if (resultSet.getString("accountType").equals("BLUE")) {
                String firstName = resultSet.getString("firstName");
                String lastName = resultSet.getString("lastName");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                String phoneNumber = resultSet.getString("phoneNumber");
                String email = resultSet.getString("email");
                Date birthDate = resultSet.getDate("birthDate");
                Date entranceDate = resultSet.getDate("signUpDate");
                user = new BluePremium(firstName, lastName, phoneNumber, username, birthDate, password, email);
                user.setId(id);
                user.setEntranceDate(entranceDate);
                return user;
            } else {
                String firstName = resultSet.getString("firstName");
                String lastName = resultSet.getString("lastName");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                String phoneNumber = resultSet.getString("phoneNumber");
                String email = resultSet.getString("email");
                Date birthDate = resultSet.getDate("birthDate");
                Date entranceDate = resultSet.getDate("signUpDate");
                user = new GoldPremium(firstName, lastName, phoneNumber, username, birthDate, password, email);
                user.setId(id);
                user.setEntranceDate(entranceDate);
                return user;
            }
        } catch (SQLException e) {
           return null;
        }
    }
}
