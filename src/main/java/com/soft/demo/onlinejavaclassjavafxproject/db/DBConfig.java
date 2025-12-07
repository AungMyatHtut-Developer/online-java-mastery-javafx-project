package com.soft.demo.onlinejavaclassjavafxproject.db;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.jdbc.core.JdbcTemplate;

public class DBConfig {

    private static JdbcTemplate jdbcTemplate;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/student_management_system_db");
        config.setUsername("root");
        config.setPassword("root");

        HikariDataSource dataSource = new HikariDataSource(config);
        jdbcTemplate = new JdbcTemplate(dataSource);
        System.out.println("Database connection established");
    }

    public static JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }
}
