package com.example.xsimulation.Controller;

import com.example.xsimulation.Exception.*;
import com.example.xsimulation.Model.*;
import com.example.xsimulation.server.repository.FollowRepository;
import com.example.xsimulation.server.repository.IRepository;
import com.example.xsimulation.server.repository.PostRepository;
import com.example.xsimulation.server.repository.UserRepository;

import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.regex.Pattern;


import java.util.ArrayList;

public class UserController {

    private NormalUser userInstance;
    private final String passwordPattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@_+*]).{6,}$";
    private final String usernamePattern = "^[A-Za-z0-9_.?]{6,}$";
    private final String phoneNumberPattern = "^[0-9]{11}$";
    private final String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public String signUp(String firstName, String lastName, String phoneNumber, String username,
                         Date birthDate, String password, String confirmPassword, String email) throws AuthenticationException {
        IRepository<User> repository = UserRepository.getInstance();

        userInstance = new NormalUser(firstName, lastName, phoneNumber, username, birthDate, password, email);
        LocalDate currentDate = LocalDate.now();

        if (firstName != null && lastName != null && birthDate != null &&
                email != null && phoneNumber != null && username != null && password != null && confirmPassword != null) {

            if (!password.equals(confirmPassword)) {
                throw new WrongPasswordException();
            }
            userInstance.setFirstName(firstName);
            userInstance.setLastName(lastName);
            userInstance.setBirthDate(birthDate);

            if (isValid(email, emailPattern)) {
                for(User user : repository.findAll()){
                    if (user.getEmail().equals(email)){
                        throw new DuplicateEmailException();
                    }
                }
                userInstance.setEmail(email);
            } else {
                return "Invalid email";
            }

            if (isValid(phoneNumber, this.phoneNumberPattern)) {
                userInstance.setPhoneNumber(phoneNumber);
            } else {
                throw new InvalidPhoneNumberException();
            }

            if (isValid(username, this.usernamePattern)) {
                for(User user: repository.findAll()){
                    if (username.equals(user.getUsername())){
                        throw new DuplicateUsernameException();
                    }
                }
                userInstance.setUsername(username);
            } else {
                return "Invalid username";
            }


            if (isValid(password, this.passwordPattern)) {
                userInstance.setPassword(password);
            } else {
                return "Invalid password";
            }

            userInstance.setEntranceDate(Date.valueOf(currentDate));
            userInstance.setProfilePicture(null);
            userInstance.setUserSign(null);
            repository.add(userInstance);
            return "Sign Up Completed Successfully!";
        } else {
            return "You can't leave a field blank!";
        }
    }

    public User Login(String usernameOrEmail, String password) throws AuthenticationException {

        if (usernameOrEmail == null || password == null) {
            throw new WrongPasswordException();
        }
        IRepository<User> repository = UserRepository.getInstance();
        for (User userCheck : repository.findAll()) {
            if (userCheck.getEmail().equals(usernameOrEmail)
                    || userCheck.getUsername().equals(usernameOrEmail)) {

                if (!userCheck.getPassword().equals(password)) {
                    throw new WrongPasswordException();
                }
                return userCheck;
            }
        }
        throw new UserNotFoundException();
    }

    public String showAccountInfo() {
        return userInstance.setUserInfo();
    }

    public User searchUser(int id) throws UserNotFoundException{
        IRepository<User> repository = UserRepository.getInstance();
        User user = repository.findById(id);
        if(user == null){
            throw new UserNotFoundException();
        }
        return user;
    }

    public ArrayList<Integer> showFollowers() {
        return userInstance.getFollowersIdArrayList();
    }

    public ArrayList<Integer> showFollowings() {
        return userInstance.getFollowingsIdArrayList();
    }

    public String showUserInfo(User user) {

        StringBuilder userInfo = new StringBuilder();
        userInfo.append("Username: " + user.getUsername() + "   Followers:" + user.getFollowersIdArrayList().size() +
                "Followings: " + user.getFollowingsIdArrayList().size() + "   Name: " + user.getFirstName() + " " + user.getLastName());

        return userInfo.toString();
    }

    public String chargeToken(int credit) {
        if (credit > 0) {
            userInstance.setToken(credit * 1000);
            return "Token Wallet Was Charged Successfully!";
        } else {
            return "Invalid Amount!";
        }
    }

    public void reportUser(User user, String reportMessage) {

        ReportController reportController = new ReportController();
        reportController.submitReportForUsers(userInstance.getId(), reportMessage, user.getId());
    }

    public boolean editUserInfo(String firstName, String lastName, String biography, String password) {
        if (firstName != null) {
            userInstance.setFirstName(firstName);
        }
        if (lastName != null) {
            userInstance.setLastName(lastName);
        }
        if (password != null) {
            if (isValid(password, passwordPattern)) {
                userInstance.setPassword(password);
            }
        }
        if (biography != null) {
            userInstance.setBiography(biography);
        }
        IRepository<User> repository = UserRepository.getInstance();
        return repository.update(userInstance.getId(), userInstance);
    }


    public boolean follow(User target) throws AuthenticationException, SQLException {
        FollowRepository followRepository = FollowRepository.getInstance();
        User current = SessionManager.getInstance().getCurrentUser();
        if(current.getId() == target.getId()){
            throw new CanNotFollowYourselfException();
        }
        try {
            return followRepository.follow(current, target);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean unfollow(User target) throws SQLException {
        FollowRepository followRepository = FollowRepository.getInstance();
        User current = SessionManager.getInstance().getCurrentUser();
        return followRepository.unfollow(current, target);
    }

    public boolean isFollowing(User target) throws SQLException {
        FollowRepository followRepository = FollowRepository.getInstance();
        User current = SessionManager.getInstance().getCurrentUser();
        return followRepository.isFollowing(current, target);
    }

    public int getFollowersCount(User user) throws SQLException {
        FollowRepository followRepository = FollowRepository.getInstance();
        return followRepository.getFollowersCount(user);
    }

    public int getFollowingCount(User user) throws SQLException {
        FollowRepository followRepository = FollowRepository.getInstance();
        return followRepository.getFollowingCount(user);
    }

    public ArrayList<User> getFollowers(User user) throws SQLException {
        FollowRepository followRepository = FollowRepository.getInstance();
        return followRepository.getFollowers(user);
    }

    public ArrayList<User> getFollowings(User user) throws SQLException {
        FollowRepository followRepository = FollowRepository.getInstance();
        return followRepository.getFollowing(user);
    }

    public void likeAPost(Post post) {
        IRepository<Post> repository = PostRepository.getInstance();
        if (!post.isDeleted()) {
            post.setLikes(post.getLikes() + 1);
            userInstance.getLikedPostsIdArrayList().add(post.getPostID());
            repository.update(post.getPostID(), post);
        }
    }

    public String chargeCredit(int credit) {

        if (credit > 0) {
            userInstance.setCredit(credit);
            return "Wallet Charged Successfully!";
        } else {
            return "Invalid Amount!";
        }
    }

    public String subscribeToPremium(String premiumType) throws NotEnoughBalanceException {
        IRepository<User> repository = UserRepository.getInstance();
        if (premiumType.equals("Blue")) {
            if (userInstance.getCredit() >= 9) {
                BluePremium bluePremiumUser = new BluePremium(userInstance.getFirstName(), userInstance.getLastName(),
                        userInstance.getPhoneNumber(), userInstance.getUsername(), userInstance.getBirthDate(),
                        userInstance.getPassword(), userInstance.getEmail());

                userInstance.setToken(3000);
                userInstance.setCredit(-9);
                repository.update(userInstance.getId(), userInstance);
                return "Subscription Added Successfully!";
            } else {
                throw new NotEnoughBalanceException();
            }
        } else {

            if (userInstance.getCredit() >= 19) {
                GoldPremium goldPremiumUser = new GoldPremium(userInstance.getFirstName(), userInstance.getLastName(),
                        userInstance.getPhoneNumber(), userInstance.getUsername(), userInstance.getBirthDate(),
                        userInstance.getPassword(), userInstance.getEmail());

                userInstance.setToken(3000);
                userInstance.setCredit(-19);
                repository.update(userInstance.getId(), userInstance);

                return "Subscription Added Successfully!";
            } else {
                throw new NotEnoughBalanceException();
            }
        }
    }

    public void blockUser(User user) {
        userInstance.getBlockedUsers().add(user.getId());
    }

    public void unblockUser(User user) {

        for (int userCheckId : userInstance.getBlockedUsers()) {
            if (user.getId() == (userCheckId)) {
                userInstance.getBlockedUsers().remove(user.getId());
            }
        }
    }

    private boolean isValid(String inputText, String pattern) {
        if (Pattern.matches(pattern, inputText)) {
            return true;
        } else {
            return false;
        }
    }

    private boolean usernameAlreadyExists(String username) {
        IRepository<User> repository = UserRepository.getInstance();
        for (User user : repository.findAll()) {
            if (user.getUsername().equals(username)) {
                return false;
            }
        }
        return true;
    }

    public void setUserInstance(NormalUser user) {
        this.userInstance = user;
    }

    public User findUserById(int id) {
        IRepository<User> repository = UserRepository.getInstance();
        return repository.findById(id);
    }

    public User getCurrentCreatedUser() {
        return userInstance;
    }

}