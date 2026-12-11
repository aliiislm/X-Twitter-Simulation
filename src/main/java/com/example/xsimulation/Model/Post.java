package com.example.xsimulation.Model;

import javafx.geometry.Pos;

import java.util.ArrayList;
import java.util.Date;

public class Post implements Comparable<Post> {
    private int postID;
    private String postText;
    private String pictorialContentPath;
    private int authorID;
    private Date generationDate;
    private ArrayList<Integer> usersWhoLikedThePostID;
    private int fatherPostID;
    private ArrayList<Post> listOfRepliedPostsID;
    private int views;
    private int likes;
    private boolean blocked;
    private boolean deleted;
    private String postLink;

    public void setFatherPostID(int fatherPostID) {
        this.fatherPostID = fatherPostID;
    }

    public Post() {
        usersWhoLikedThePostID = new ArrayList<Integer>();
        listOfRepliedPostsID = new ArrayList<Post>();
    }

    public int getPostID() {
        return postID;
    }

    public String getPostText() {
        return postText;
    }

    public void setViews(int views) {
        this.views += views;
    }

    public void setLikes(int likes) {
        this.likes += likes;
    }

    public int getViews() {
        return views;
    }

    public int getLikes() {
        return likes;
    }

    public void setPostText(String postText) {
        this.postText = postText;
    }

    public void setGenerationDate(Date generationDate) {
        this.generationDate = generationDate;
    }

    public void setAuthorID(int authorID) {
        this.authorID = authorID;
    }

    public void setPictorialContentPath(String pictorialContentPath) {
        this.pictorialContentPath = pictorialContentPath;
    }

    public String getPictorialContentPath() {
        return pictorialContentPath;
    }

    public void setPostID(int postID) {
        this.postID = postID;
    }

    public int getAuthorID() {
        return authorID;
    }

    public int getFatherPostID() {
        return fatherPostID;
    }

    public Date getGenerationDate() {
        return generationDate;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public String getPostLink() {
        return postLink;
    }

    public void setPostLink(String postLink) {
        this.postLink = postLink;
    }

    public ArrayList<Post> getListOfRepliedPostsID() {
        return listOfRepliedPostsID;
    }

    @Override
    public int compareTo(Post post) {
        if (this.getPostText().equals(post.getPostText())){
            return 1;
        }
        else {
            return 0;
        }
    }
}