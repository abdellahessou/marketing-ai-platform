package com.marketingai.platform.dto;




import lombok.Data;


@Data
public class PostRequest {


    private String productName;


    private String description;


    private String targetAudience;


    private String platform;


    private String tone;


}