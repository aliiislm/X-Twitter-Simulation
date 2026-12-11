package com.example.xsimulation.server.repository;

import com.example.xsimulation.Model.Hashtag;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HashtagRepository implements IRepository<Hashtag>{

    private String username;
    private String password;
    private String URL;
    private Connection connection;

    private static HashtagRepository hashtagRepository;

    private HashtagRepository() throws SQLException {
        this.URL = "jdbc:mysql://localhost/x_simulation";
        this.username = "root";
        this.password = "aliii86slm";
        this.connection = DriverManager.getConnection(URL, username, password);
    }

    public static HashtagRepository getInstance() throws SQLException {
        if (hashtagRepository == null){
            hashtagRepository = new HashtagRepository();
        }
        return hashtagRepository;
    }

    @Override
    public boolean add(Hashtag entity) {
        try{
            String cmd = "INSERT INTO hashtags (title) VALUES (?)";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setString(1, entity.getTitle());
            statement.execute();
        }
        catch (SQLException e){
            return false;
        }
        return  true;
    }

    @Override
    public boolean delete(int id) {
        try {
            String cmd = "DELETE FROM hashtags WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, id);
            statement.execute();
        } catch (SQLException e) {
            return  false;
        }
        return true;
    }

    @Override
    public boolean update(int id, Hashtag entity) {
        try {
            String cmd = "UPDATE hashtags SET title = ? WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setString(1, entity.getTitle());
            statement.setInt(2, id);
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public List<Hashtag> findAll() {
        List<Hashtag> hashtags = new ArrayList<Hashtag>();
        try{
            String cmd = "SELECT * FROM hashtags";
            PreparedStatement statement = connection.prepareStatement(cmd);
            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                Hashtag hashtag = new Hashtag();
                String hashtagTitle = resultSet.getNString("title");
                int hashtagId = resultSet.getInt("id");
                int usage = resultSet.getInt("usageCounter");
                hashtag.setTitle(hashtagTitle);
                hashtag.setHashtagID(hashtagId);
                hashtag.setHashtagUsageCounter(usage);
                hashtags.add(hashtag);
            }
        } catch (SQLException e) {
            return null;
        }
        return hashtags;
    }

    @Override
    public Hashtag findById(int id) {
        Hashtag hashtag;
        try{
            String cmd = "SELECT * FROM hashtags WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            hashtag = new Hashtag();
            hashtag.setTitle(resultSet.getString("title"));
            hashtag.setHashtagID(resultSet.getInt("id"));
            hashtag.setHashtagUsageCounter(resultSet.getInt("usageCounter"));
        }
        catch (SQLException e){
            return null;
        }
        return hashtag;
    }
}
