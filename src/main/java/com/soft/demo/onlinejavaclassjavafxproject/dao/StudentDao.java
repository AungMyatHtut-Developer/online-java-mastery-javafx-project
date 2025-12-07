package com.soft.demo.onlinejavaclassjavafxproject.dao;

import com.soft.demo.onlinejavaclassjavafxproject.db.DBConfig;
import com.soft.demo.onlinejavaclassjavafxproject.entity.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.List;

public class StudentDao {

    private JdbcTemplate jdbcTemplate = DBConfig.getJdbcTemplate();


    //get all students
    public List<Student> getAllStudents() {
        return jdbcTemplate.query("select * from student", new BeanPropertyRowMapper<>(Student.class));
    }

    //insert new student
    public void inset(Student student) {
        jdbcTemplate.update(
                "insert  into student (name, age, address, create_time) values (?,?,?,?)",
                student.getName(),
                student.getAge(),
                student.getAddress(),
                student.getCreateTime());
    }

    //update student
    public void update(Student student) {
        jdbcTemplate.update(
                "update student set name = ? , age = ? , address = ?, update_time = ? where id = ?",
                student.getName(),
                student.getAge(),
                student.getAddress(),
                LocalDateTime.now(),
                student.getId()
        );
    }

    //delete student
    public void delete(int id) {
        jdbcTemplate.update("delete from student where id = ?", id);
    }


}
