package com.example.xsimulation.Model;

import java.util.ArrayList;
import java.util.Date;

public abstract class User extends Account{

    private int credit;
    private ArrayList <Integer> followingsIdArrayList;
    private ArrayList <Integer> followersIdArrayList;
    private int token;
    private String biography;
    private ArrayList<Integer> postsIdArrayList;
    private ArrayList<Integer> likedPostsIdArrayList;
    private String userSign;
    private boolean blocked;
    private StringBuilder userInfo;
    private ArrayList<Hashtag> favoriteHashtags;
    private ArrayList<Integer> blockedUsers;

    public User(String firstName, String lastName, String phoneNumber, String username,
                Date birthDate, String password, String email) {

        super(firstName, lastName, phoneNumber, username, birthDate, password, email);
        followersIdArrayList = new ArrayList<Integer>();
        followingsIdArrayList = new ArrayList<Integer>();
        postsIdArrayList = new ArrayList<Integer>();
        likedPostsIdArrayList = new ArrayList<Integer>();
        favoriteHashtags = new ArrayList<Hashtag>();
        blockedUsers = new ArrayList<Integer>();
        this.credit = 0;
    }


    public String getUserSign() {
        return this.userSign;
    }

    public void setUserSign(String userSign) {
        this.userSign = userSign;
    }

    public StringBuilder getUserInfo() {
        return userInfo;
    }

    public String setUserInfo() {

        return this.userInfo.append(String.format("Username: " + this.getUsername() +
                "   Full Name: " + this.getFirstName() + " " + this.getLastName() + "   Email: " + this.getEmail()
                + "   Phone Number: " + this.getPhoneNumber() + "   Birth Date: " + this.getBirthDate(), "YYYY/DD/MM")).toString();
    }

    public ArrayList<Hashtag> getFavoriteHashtags() {
        return favoriteHashtags;
    }

    public ArrayList<Integer> getFollowingsIdArrayList() {
        return followingsIdArrayList;
    }

    public ArrayList<Integer> getFollowersIdArrayList() {
        return followersIdArrayList;
    }

    public int getToken() {
        return token;
    }

    public void setToken(int token) {
        this.token += token;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public ArrayList<Integer> getLikedPostsIdArrayList() {
        return likedPostsIdArrayList;
    }

    public void setCredit(int credit) {
        this.credit += credit;
    }

    public int getCredit() {
        return credit;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public ArrayList<Integer> getBlockedUsers() {
        return blockedUsers;
    }

    public ArrayList<Integer> getPostsIdArrayList() {
        return postsIdArrayList;
    }
}
