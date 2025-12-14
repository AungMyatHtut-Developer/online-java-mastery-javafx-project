package com.soft.demo.onlinejavaclassjavafxproject.entity;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {

    private int id;
    private String username;
    private String password;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public User(String username, String password, LocalDateTime createTime) {
        this.username = username;
        this.password = password;
        this.createTime = createTime;
    }
}
