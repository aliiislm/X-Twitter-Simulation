package com.example.xsimulation.Model;
import com.example.xsimulation.Controller.HashtagController;

import java.sql.SQLException;
import java.util.ArrayList;

public class Database {
    private static ArrayList <User> usersArrayList = new ArrayList<User>();
    private static ArrayList <Post> postsArrayList = new ArrayList<Post>();
    private static ArrayList <Hashtag> hashtagsArrayList = new ArrayList<Hashtag>();
    private static ArrayList <Report> reportsArrayList = new ArrayList<Report>();
    private static ArrayList<String> usernamesArrayList = new ArrayList<String>();

    public static void setPrimaryHashtags() throws SQLException {
        HashtagController hashtagController = new HashtagController();
        Hashtag news = hashtagController.createHashtag("News");
        Hashtag sports = hashtagController.createHashtag("Sports");
        Hashtag education = hashtagController.createHashtag("Education");
        Hashtag gaming = hashtagController.createHashtag("Gaming");
        Hashtag technology = hashtagController.createHashtag("Technology");
        Hashtag art = hashtagController.createHashtag("Art");

        Database.getHashtagsArrayList().add(news);
        Database.getHashtagsArrayList().add(sports);
        Database.getHashtagsArrayList().add(education);
        Database.getHashtagsArrayList().add(gaming);
        Database.getHashtagsArrayList().add(technology);
        Database.getHashtagsArrayList().add(art);
    }



    public static ArrayList<User> getUsersArrayList() {
        return usersArrayList;
    }

    public static ArrayList<Post> getPostsArrayList() {
        return postsArrayList;
    }

    public static ArrayList<Hashtag> getHashtagsArrayList() {
        return hashtagsArrayList;
    }

    public static ArrayList<Report> getReportsArrayList() {
        return reportsArrayList;
    }

    public static ArrayList<String> getUsernamesArrayList() {
        return usernamesArrayList;
    }

    public static void addUser(User user){
        usersArrayList.add(user);
    }

    public static void addPost(Post post){
        postsArrayList.add(post);
    }

    public static void addHashtag(Hashtag hashtag){
        hashtagsArrayList.add(hashtag);
    }

    public static void addReport(Report report){
        reportsArrayList.add(report);
    }

    public static void addUsername(String username){
        usernamesArrayList.add(username);
    }

    public static void removeUser(User user){
        usersArrayList.remove(user);
    }

    public static void updateUser(User updatedUser){
        for(int i=0; i<usersArrayList.size(); i++){
            User user = usersArrayList.get(i);
            if(user.getId()==(updatedUser.getId())){
                usersArrayList.set(i, updatedUser);
            }
        }
    }
}
