package com.marketingai.platform.service;



import org.springframework.stereotype.Service;

import com.marketingai.platform.ai.agent.post.PostCreatorAgent;
import com.marketingai.platform.dto.PostRequest;
import com.marketingai.platform.dto.PostResponse;



@Service
public class PostService {


    private final PostCreatorAgent agent;



    public PostService(PostCreatorAgent agent){

        this.agent = agent;

    }



    public PostResponse create(PostRequest request){

        return agent.generate(request);

    }


}