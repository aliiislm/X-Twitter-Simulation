package com.example.xsimulation.server.repository;

import com.example.xsimulation.Exception.AlreadyFollowingException;
import com.example.xsimulation.Exception.AuthenticationException;
import com.example.xsimulation.Exception.CanNotFollowYourselfException;
import com.example.xsimulation.Model.User;

import java.sql.*;
import java.util.ArrayList;

public class FollowRepository {

    private String username;
    private String password;
    private String URL;
    private Connection connection;

    private static FollowRepository followRepository;

    private FollowRepository() throws SQLException {
        this.URL = "jdbc:mysql://localhost/x_simulation";
        this.username = "root";
        this.password = "aliii86slm";
        this.connection = DriverManager.getConnection(URL, username, password);
    }

    public static FollowRepository getInstance() throws SQLException {
        if (followRepository == null){
            followRepository = new FollowRepository();
        }
        return  followRepository;
    }

    public boolean follow(User follower, User following) throws Exception {
        try {
            if (follower.getId() == following.getId()) {
                throw new CanNotFollowYourselfException();
            }
            if (isFollowing(follower, following)){
                throw new AlreadyFollowingException();
            }
            String cmd = "SELECT * FROM follows WHERE followerId = ? AND followingId = ?";
            PreparedStatement checkStatement = connection.prepareStatement(cmd);
            checkStatement.setInt(1, follower.getId());
            checkStatement.setInt(2, following.getId());
            ResultSet resultSet = checkStatement.executeQuery();
            if (resultSet.next()) {
                return false;
            }
            String cmd2 = "INSERT INTO follows(followerId, followingId) VALUES (?, ?)";
            PreparedStatement statement = connection.prepareStatement(cmd2);
            statement.setInt(1, follower.getId());
            statement.setInt(2, following.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    public boolean unfollow(User follower, User following) {
        try {
            String cmd = "DELETE FROM follows WHERE followerId = ? AND followingId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, follower.getId());
            statement.setInt(2, following.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    public boolean isFollowing(User follower, User following) {
        try {
            String cmd = "SELECT * FROM follows WHERE followerId = ? AND followingId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, follower.getId());
            statement.setInt(2, following.getId());
            ResultSet resultSet = statement.executeQuery();
            resultSet.next();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    public int getFollowersCount(User user) {
        try {
            String cmd = "SELECT COUNT(*) FROM follows WHERE followingId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, user.getId());
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt(1);
            }

        } catch (SQLException e) {

        }
        return 0;
    }

    public int getFollowingCount(User user) {
        try {
            String cmd = "SELECT COUNT(*) FROM follows WHERE followerId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, user.getId());
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt(1);
            }
        } catch (SQLException e) {}
        return 0;
    }

    public ArrayList<User> getFollowers(User user) {
        ArrayList<User> followers = new ArrayList<User>();

        try {
            String cmd = "SELECT u.* FROM users u JOIN follows f ON u.id = f.followerId WHERE f.followingId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, user.getId());
            ResultSet resultSet = statement.executeQuery();
            IRepository<User> repository = UserRepository.getInstance();
            while (resultSet.next()) {
                followers.add(repository.findById(resultSet.getInt("id")));
            }
        } catch (SQLException e) {
            return null;
        }
        return followers;
    }

    public ArrayList<User> getFollowing(User user) {
        ArrayList<User> following = new ArrayList<>();

        try {
            String cmd = "SELECT u.* FROM users u JOIN follows f ON u.id = f.followingId WHERE f.followerId = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, user.getId());
            ResultSet resultSet = statement.executeQuery();
            IRepository<User> repository = UserRepository.getInstance();
            while (resultSet.next()) {
                following.add(repository.findById(resultSet.getInt("id")));
            }
        } catch (SQLException e) {
            return null;
        }
        return following;
    }

}
