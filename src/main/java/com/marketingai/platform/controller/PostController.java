package com.marketingai.platform.controller;




import org.springframework.web.bind.annotation.*;

import com.marketingai.platform.dto.PostRequest;
import com.marketingai.platform.dto.PostResponse;
import com.marketingai.platform.service.PostService;



@RestController
@RequestMapping("/api/posts")
public class PostController {


    private final PostService service;



    public PostController(PostService service){

        this.service = service;

    }



    @PostMapping("/generate")
    public PostResponse generate(
            @RequestBody PostRequest request
    ){

        return service.create(request);

    }


}