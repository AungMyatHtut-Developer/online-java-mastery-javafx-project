package com.soft.demo.onlinejavaclassjavafxproject.dao;

import com.soft.demo.onlinejavaclassjavafxproject.db.DBConfig;
import com.soft.demo.onlinejavaclassjavafxproject.entity.Student;
import com.soft.demo.onlinejavaclassjavafxproject.entity.User;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDateTime;
import java.util.List;

public class UserDao {

    private JdbcTemplate jdbcTemplate = DBConfig.getJdbcTemplate();


    //get all users
    public List<User> getAllUsers() {
        return jdbcTemplate.query("select * from users", new BeanPropertyRowMapper<>(User.class));
    }

    //get user by username
    public User getUserByUserName(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        User user = null;
        try {
            // Use queryForObject for a single result
            user = jdbcTemplate.queryForObject(
                    sql,
                    new Object[]{username}, // Arguments passed to the prepared statement
                    new BeanPropertyRowMapper<>(User.class) // Custom RowMapper implementation
            );
        } catch (Exception e) {
            e.printStackTrace();
            return user;
        }finally {
            return user;
        }
    }

//    //insert new student
//    public void inset(Student student) {
//        jdbcTemplate.update(
//                "insert  into student (name, age, address, create_time) values (?,?,?,?)",
//                student.getName(),
//                student.getAge(),
//                student.getAddress(),
//                student.getCreateTime());
//    }
//
//    //update student
//    public void update(Student student) {
//        jdbcTemplate.update(
//                "update student set name = ? , age = ? , address = ?, update_time = ? where id = ?",
//                student.getName(),
//                student.getAge(),
//                student.getAddress(),
//                LocalDateTime.now(),
//                student.getId()
//        );
//    }
//
//    //delete student
//    public void delete(int id) {
//        jdbcTemplate.update("delete from student where id = ?", id);
//    }
}
