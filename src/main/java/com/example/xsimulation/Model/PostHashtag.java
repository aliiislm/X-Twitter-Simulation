package com.example.xsimulation.Model;

public class PostHashtag {

    private int postId;
    private int hashtagId;

    public PostHashtag(int postId, int hashtagId){
        this.postId = postId;
        this.hashtagId = hashtagId;
    }

    public int getPostId(){
        return postId;
    }

    public int getHashtagId(){
        return hashtagId;
    }
}
