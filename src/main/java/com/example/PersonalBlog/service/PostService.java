package com.example.PersonalBlog.service;

import com.example.PersonalBlog.model.Post;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {

    private final ObjectMapper objectMapper;
    private final File jsonFile;

    public PostService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.jsonFile = new File("src/main/resources/static/posts.json");
        initialiseJsonFile();
    }

    private void initialiseJsonFile() {
        try {
            if (!jsonFile.exists()) {
                jsonFile.getParentFile().mkdirs();
                if (jsonFile.createNewFile()) {
                    objectMapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, new ArrayList<>());
                    System.out.println("Created new posts.json file");
                }
            }
        } catch (IOException e) {
            System.err.println("Error initializing JSON file: " + e.getMessage());
        }
    }

    public void savePostToFile(Post post) {
        List<Post> posts = getAllPosts();
        int maxId = posts.stream()
                .map(p -> {
                    try {
                        return Integer.parseInt(p.getId());
                    } catch (NumberFormatException e) {
                        return 0;
                    }
                })
                .max(Integer::compareTo)
                .orElse(0);
        post.setId(Integer.toString(maxId + 1));
        post.setDate(LocalDateTime.now());
        posts.add(post);
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, posts);
        } catch (IOException e) {
            throw new RuntimeException("Error saving post to file", e);
        }
    }

    public List<Post> getAllPosts() {
        if (!jsonFile.exists()) {
            return new ArrayList<>();
        }
        try {
            if (jsonFile.length() == 0) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(jsonFile, new TypeReference<List<Post>>() {});
        } catch (IOException e) {
            // If file is empty or corrupted, return an empty list
            return new ArrayList<>();
        }
    }

    public Post getPostById(int postId) {
        return getAllPosts().stream()
                .filter(p -> {
                    try {
                        return Integer.parseInt(p.getId()) == postId;
                    } catch (NumberFormatException e) {
                        return false;
                    }
                })
                .findFirst()
                .orElse(null);
    }

    public void updatePost(Post updatedPost) {
        List<Post> posts = getAllPosts();
        for (int i = 0; i < posts.size(); i++) {
            if (posts.get(i).getId().equals(updatedPost.getId())) {
                posts.set(i, updatedPost);
                break;
            }
        }
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, posts);
        } catch (IOException e) {
            throw new RuntimeException("Error updating post in file", e);
        }
    }

    public void deletePost(int postId) {
        List<Post> posts = getAllPosts();
        posts.removeIf(post -> {
            try {
                return Integer.parseInt(post.getId()) == postId;
            } catch (NumberFormatException e) {
                return false;
            }
        });
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, posts);
        } catch (IOException e) {
            throw new RuntimeException("Error deleting post from file", e);
        }
    }
}
