package com.example.PersonalBlog.model;

import java.time.LocalDateTime;

public class Post {
    private String id;
    private String title;
    private String content;
    private LocalDateTime date;

    public Post(String id, String title, String content, LocalDateTime date) {
        this.id = id;
        this.title = title;
        this.content = content;
        if (date == null) {
            this.date = LocalDateTime.now();
        } else {
            this.date = date;
        }
    }

    public Post() {

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", date=" + date +
                '}';
    }
}
