package com.soft.demo.onlinejavaclassjavafxproject.entity;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Student {
    private int id;
    private String name;
    private int age;
    private String address;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public Student(String name, int age, String address, LocalDateTime createTime) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.createTime = createTime;
    }
}
