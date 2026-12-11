package com.example.xsimulation.server.repository;

import com.example.xsimulation.Model.Post;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostRepository implements IRepository<Post>{
    private String username;
    private String password;
    private String URL;
    private Connection connection;

    private static PostRepository postRepository;

    private PostRepository() throws SQLException {
        this.URL = "jdbc:mysql://localhost/x_simulation";
        this.username = "root";
        this.password = "aliii86slm";
        this.connection = DriverManager.getConnection(URL, username, password);
    }

    public static PostRepository getInstance(){
        if(postRepository == null){
            try
            {
                postRepository = new PostRepository();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return  postRepository;
    }

    @Override
    public boolean add(Post entity) {

        try{
            String cmd = "INSERT INTO posts (authorId, postLink, postText, contentPath, generationDate) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, entity.getAuthorID());
            statement.setString(2, entity.getPostLink());
            statement.setString(3, entity.getPostText());
            statement.setString(4, entity.getPictorialContentPath());
            java.sql.Date sqlDate = new java.sql.Date(entity.getGenerationDate().getTime());
            statement.setDate(5,sqlDate);
            statement.execute();
        }
        catch (SQLException e){
            return false;
        }
        return true;
    }

    @Override
    public boolean delete(int id) {
        try{
            String cmd = "DELETE FROM posts WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, id);
            statement.execute();
        }
        catch (SQLException e){
            return false;
        }
        return true;
    }

    @Override
    public boolean update(int id, Post entity) {
        try {
            String cmd = "UPDATE posts SET views=?, likes=?, deleted=?, blocked=?, postText=?, contentPath=?, parentPostId=? WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, entity.getViews());
            statement.setInt(2, entity.getLikes());
            statement.setBoolean(3, entity.isDeleted());
            statement.setBoolean(4, entity.isBlocked());
            statement.setString(5, entity.getPostText());
            statement.setString(6, entity.getPictorialContentPath());
            statement.setInt(7, entity.getFatherPostID());
            statement.setInt(8, id);
            statement.execute();
        }
        catch (SQLException e){
            return false;
        }
        return true;
    }

    @Override
    public List<Post> findAll() {
        List<Post> posts = new ArrayList<Post>();
        Post post;
        try{
            String cmd = "SELECT * FROM posts";
            PreparedStatement statement = connection.prepareStatement(cmd);
            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                int id = resultSet.getInt("id");
                int authorId = resultSet.getInt("authorId");
                int views = resultSet.getInt("views");
                int likes = resultSet.getInt("likes");
                String postText = resultSet.getString("postText");
                String postLink = resultSet.getString("postLink");
                int parentPostId = resultSet.getInt("parentPostId");
                boolean deleted = resultSet.getBoolean("deleted");
                boolean blocked = resultSet.getBoolean("blocked");
                String contentPath = resultSet.getString("contentPath");
                Date generationDate = resultSet.getDate("generationDate");

                post = new Post();
                post.setPostID(id);
                post.setPostText(postText);
                post.setPostLink(postLink);
                post.setLikes(likes);
                post.setViews(views);
                post.setBlocked(blocked);
                post.setDeleted(deleted);
                post.setAuthorID(authorId);
                post.setGenerationDate(generationDate);
                post.setPictorialContentPath(contentPath);
                post.setFatherPostID(parentPostId);

                posts.add(post);
            }
        }
        catch (SQLException e){
            return null;
        }
        return posts;
    }

    @Override
    public Post findById(int id) {
        Post post;
        try{
            String cmd = "SELECT * FROM posts WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            int authorId = resultSet.getInt("authorId");
            int views = resultSet.getInt("views");
            int likes = resultSet.getInt("likes");
            String postText = resultSet.getString("postText");
            String postLink = resultSet.getString("postLink");
            int parentPostId = resultSet.getInt("parentPostId");
            boolean deleted = resultSet.getBoolean("deleted");
            boolean blocked = resultSet.getBoolean("blocked");
            String contentPath = resultSet.getString("contentPath");
            Date generationDate = resultSet.getDate("generationDate");

            post = new Post();
            post.setPostID(id);
            post.setPostText(postText);
            post.setPostLink(postLink);
            post.setLikes(likes);
            post.setViews(views);
            post.setBlocked(blocked);
            post.setDeleted(deleted);
            post.setAuthorID(authorId);
            post.setGenerationDate(generationDate);
            post.setPictorialContentPath(contentPath);
            post.setFatherPostID(parentPostId);
        }
        catch (SQLException e){
            return null;
        }
        return post;
    }
}
