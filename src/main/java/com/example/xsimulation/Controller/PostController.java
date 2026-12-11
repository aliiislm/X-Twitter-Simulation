package com.example.xsimulation.Controller;

import com.example.xsimulation.Exception.EmptyPostException;
import com.example.xsimulation.Exception.PostNotFoundException;
import com.example.xsimulation.Exception.UserNotFoundException;
import com.example.xsimulation.Model.*;
import com.example.xsimulation.server.repository.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class PostController {

    private Post post;
    private Date currentDate = new Date();

    public Post createPost(String postText, String pictorialContentPath, User user) throws SQLException, EmptyPostException {

        post = new Post();
        if (postText == null && pictorialContentPath==null){
            throw new EmptyPostException();
        }
        post.setPostText(postText);
        post.setPictorialContentPath(pictorialContentPath);

        post.setAuthorID(user.getId());
        post.setGenerationDate(currentDate);
        AddHashtagToPost();

        IRepository<User> repository = UserRepository.getInstance();

        for (User userSearch : repository.findAll()) {
            if (userSearch.getId() == (post.getAuthorID())) {
                if (userSearch instanceof NormalUser) {
                    userSearch.setToken(-post.getPostText().length());
                    if (post.getPictorialContentPath() != null) {
                        userSearch.setToken(-10);
                    }
                } else if (userSearch instanceof BluePremium) {
                    userSearch.setToken(-post.getPostText().length() / 2);
                    if (post.getPictorialContentPath() != null) {
                        userSearch.setToken(-5);
                    }
                } else if (userSearch instanceof GoldPremium) {
                    userSearch.setToken(-GoldPremium.getTokensPerPost());
                }
                break;
            }
        }
        post.setPostLink("https://x.com/Posts/" + "<" + post.getPostID() + ">");
        IRepository<Post> repository1 = PostRepository.getInstance();
        repository1.add(post);
        return post;
    }

    public void deletePost() throws Exception {
        IRepository<User> repository = UserRepository.getInstance();
        IRepository<Post> repository1 = PostRepository.getInstance();
        boolean find = false;
        for (User user : repository.findAll()) {
            if (user.getId() == (post.getAuthorID())) {
                find = true;
                user.getPostsIdArrayList().remove(post.getPostID());
                post.setDeleted(true);
            }
        }
        if(!find){
            throw new UserNotFoundException();
        }
        find = false;

        for (User user : repository.findAll()) {
            for (int id : user.getLikedPostsIdArrayList()) {
                if (post.getPostID() == (id)) {
                    find = true;
                    user.getLikedPostsIdArrayList().remove(id);
                    repository1.update(post.getPostID(), post);
                }
            }
        }
        if (!find){
            throw new PostNotFoundException();
        }
    }

    public boolean reportPost(String reportMessage, User user) throws PostNotFoundException {
        ReportController reportController = new ReportController();
        IRepository<Post> repository = PostRepository.getInstance();
        boolean find = false;
        for(Post post1: repository.findAll()){
            if (post.getPostID()==(post1.getPostID())){
                find = true;
            }
        }
        if (!find){
            throw new PostNotFoundException();
        }
        reportController.submitReportForPosts(user.getId(), reportMessage, post.getPostID());
        return true;
    }

    public void AddHashtagToPost() throws SQLException {
        IRepository<Hashtag> repository = HashtagRepository.getInstance();

        String[] words = post.getPostText().split("\\s+");
        for (String word : words) {
            if (!word.startsWith("#") || word.length() == 1) {
                continue;
            }
            String hashtagTitle = word.substring(1);
            boolean found = false;
            IRepository<PostHashtag> repository1 = PostHashtagRepository.getInstance();
            for (Hashtag hashtag : repository.findAll()) {
                if (hashtag.getTitle().equalsIgnoreCase(hashtagTitle)) {
                    found = true;
                    hashtag.setHashtagUsageCounter(hashtag.getHashtagUsageCounter()+1);
                    repository1.add(new PostHashtag(post.getPostID(), hashtag.getHashtagID()));
                    break;
                }
            }

            if (!found) {
                Hashtag hashtag = new Hashtag();
                hashtag.setTitle(hashtagTitle);
                repository1.add(new PostHashtag(post.getPostID(), hashtag.getHashtagID()));
                hashtag.setHashtagUsageCounter(hashtag.getHashtagUsageCounter()+1);
                repository.add(hashtag);
            }
        }
    }

    public void blockAPost() {
        IRepository<Post> repository = PostRepository.getInstance();
        post.setBlocked(true);
        repository.update(post.getPostID(), post);
    }

    public void unblockAPost() {
        IRepository<Post> repository = PostRepository.getInstance();
        post.setBlocked(false);
        repository.update(post.getPostID(), post);
    }

    public boolean editPost(String postText, String pictorialContent) throws SQLException {
            post.setPostText(postText);
            AddHashtagToPost();
            post.setPictorialContentPath(pictorialContent);
            IRepository<Post> repository = PostRepository.getInstance();
            repository.update(post.getPostID(), post);
            return true;
    }

    public ArrayList<Post> searchInPosts(String searchText) {
        ArrayList<Post> searchedPosts = new ArrayList<Post>();
        IRepository<Post> repository = PostRepository.getInstance();
        for (Post postCheck : repository.findAll()) {
            if (postCheck.getPostText().contains(searchText)) {
                searchedPosts.add(postCheck);
            }
        }
        return searchedPosts;
    }

    public String sharePost() {
        return post.getPostLink();
    }

    public int replyAPost(String repliedPostText, String pictorialContent, User user) throws SQLException, EmptyPostException {
        if (post.getListOfRepliedPostsID().size() < 10000) {
            Post repliedPost = createPost(repliedPostText, pictorialContent, user);
            post.getListOfRepliedPostsID().add(repliedPost);
        }
        return post.getPostID();
    }

    public ArrayList<Post> showRepliedPosts() {

        ArrayList<Post> repliedPosts = new ArrayList<Post>();

        IRepository<Post> repository = PostRepository.getInstance();
        for (Post postID : post.getListOfRepliedPostsID()) {
            for (Post postCheck : repository.findAll()) {
                if (postID.getPostID()==(postCheck.getPostID())) {
                    repliedPosts.add(postCheck);
                }
            }
        }
        return repliedPosts;
    }

    //Receive popular posts method

    //Suggest posts to the user method

    //Sort posts method based on like and view
}
