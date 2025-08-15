package com.example.PersonalBlog.service;

import com.example.PersonalBlog.model.Post;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {

   private final ObjectMapper objectMapper;
   private final String JSON_FILE_PATH = "static/posts.json";

    public PostService(ObjectMapper objectMapper) {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        initialiseJsonFile();
    }

    //if file posts json file dosen't exists
    private void initialiseJsonFile(){
        try{
            File file = new File(JSON_FILE_PATH);
            if(!file.exists()){
                file.getParentFile().mkdir();
                savePostsToFile(new ArrayList<>());
                System.out.println("Created new posts.json file");
            }
        } catch (Exception e){
            System.err.println("Error initializing JSON file:"+ e.getMessage());
        }
    }




    private void savePostsToFile(ArrayList<Object> objects) {

    }




    public List<Post> getAllPosts() {
        return null;
    }

    public Post getPostById(int postId) {
        return null;
    }
}
