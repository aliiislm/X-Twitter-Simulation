package com.example.xsimulation.Controller;
import com.example.xsimulation.Model.Hashtag;
import com.example.xsimulation.server.repository.HashtagRepository;
import com.example.xsimulation.server.repository.IRepository;

import java.sql.SQLException;

public class HashtagController {

    private Hashtag hashtagInstance;

    public Hashtag createHashtag(String hashtagTitle) throws SQLException {

        hashtagInstance = new Hashtag();
        if(hashtagTitle != null) {
            hashtagInstance.setTitle(hashtagTitle);
            IRepository<Hashtag> repository = HashtagRepository.getInstance();
            repository.add(hashtagInstance);
        }
        return hashtagInstance;
    }

    public void deleteHashtag(Hashtag hashtag) throws SQLException {
        IRepository<Hashtag> repository = HashtagRepository.getInstance();
        repository.delete(hashtag.getHashtagID());
    }

    public int showHashtagUsageCounter(){
        hashtagInstance = new Hashtag();
        return hashtagInstance.getHashtagUsageCounter();
    }

    public Hashtag searchForHashtags(Hashtag hashtag) throws SQLException {
        IRepository<Hashtag> repository = HashtagRepository.getInstance();
        return repository.findById(hashtag.getHashtagID());
    }
}
