package com.example.xsimulation.server.repository;

import com.example.xsimulation.Model.Hashtag;
import com.example.xsimulation.Model.PostHashtag;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostHashtagRepository implements IRepository<PostHashtag> {
    private String username;
    private String password;
    private String URL;
    private Connection connection;

    private static PostHashtagRepository repository;

    private PostHashtagRepository() throws SQLException {
        this.URL = "jdbc:mysql://localhost/x_simulation";
        this.username = "root";
        this.password = "aliii86slm";
        this.connection = DriverManager.getConnection(URL, username, password);
    }

    public static PostHashtagRepository getInstance() throws SQLException {
        if (repository == null) {
            repository = new PostHashtagRepository();
        }
        return repository;
    }

    @Override
    public boolean add(PostHashtag entity) {
        try {
            String cmd = "INSERT INTO postsWithHashtags(postId, hashtagId) VALUES(?, ?)";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, entity.getPostId());
            statement.setInt(2, entity.getHashtagId());
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean delete(int hashtagId) {
        try {
            String cmd = "DELETE FROM postsWithHashtags WHERE hashtagId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, hashtagId);
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean update(int id, PostHashtag entity) {
        return false;
    }

    @Override
    public List<PostHashtag> findAll() {
        List<PostHashtag> postsWithHashtags = new ArrayList<PostHashtag>();
        PostHashtag postHashtag;
        try {
            String cmd = "SELECT * FROM postsWithHashtags";
            PreparedStatement statement = connection.prepareStatement(cmd);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                postHashtag = new PostHashtag(resultSet.getInt("postId"), resultSet.getInt("hashtagId"));
                postsWithHashtags.add(postHashtag);
            }
        } catch (SQLException e) {
            return null;
        }
        return postsWithHashtags;
    }

    @Override
    public PostHashtag findById(int postId) {
        PostHashtag postHashtag;
        try {
            String cmd = "SELECT * FROM postsWithHashtags WHERE postId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, postId);
            ResultSet resultSet = statement.executeQuery();
            postHashtag = new PostHashtag(resultSet.getInt("postId"), resultSet.getInt("hashtagId"));
        } catch (SQLException e) {
            return null;
        }
        return postHashtag;
    }

    public List<Hashtag> getHashtagsForPost(int postId) {
        List<Hashtag> hashtags = new ArrayList<Hashtag>();
        Hashtag hashtag;
        try {
            String cmd = "SELECT h.* FROM hashtags h INNER JOIN postsWithHashtags ph ON h.id = ph.hashtagId WHERE ph.postId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, postId);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                hashtag = new Hashtag();
                hashtag.setHashtagID(resultSet.getInt("id"));
                hashtag.setTitle(resultSet.getString("title"));
                hashtag.setHashtagUsageCounter(resultSet.getInt("usageCounter"));
                hashtags.add(hashtag);
            }
        } catch (SQLException e) {
            return null;
        }
        return hashtags;
    }
}
