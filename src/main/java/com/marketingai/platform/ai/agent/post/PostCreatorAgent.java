package com.marketingai.platform.ai.agent.post;



import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.marketingai.platform.dto.PostRequest;
import com.marketingai.platform.dto.PostResponse;



@Component
public class PostCreatorAgent {


    private final ChatClient chatClient;



    public PostCreatorAgent(ChatClient.Builder builder){

        this.chatClient = builder
                .defaultAdvisors()
                .build();

    }



    public PostResponse generate(PostRequest request){


        String prompt = """
                
                Tu es un expert en marketing digital.

                Crée un post publicitaire professionnel.

                Produit:
                %s


                Description:
                %s


                Audience:
                %s


                Plateforme:
                %s


                Ton:
                %s


                Le post doit contenir:
                - un titre accrocheur
                - une description
                - un appel à l'action
                - des hashtags


                """
                .formatted(
                        request.getProductName(),
                        request.getDescription(),
                        request.getTargetAudience(),
                        request.getPlatform(),
                        request.getTone()
                );



        String response =
                chatClient
                        .prompt(prompt)
                        .call()
                        .content();



        return new PostResponse(response);

    }

}