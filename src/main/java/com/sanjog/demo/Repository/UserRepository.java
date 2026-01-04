package com.sanjog.demo.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;  // Add this annotation

import com.sanjog.demo.entity.UserDetails;



@Repository  // Mark the class as a Repository
public class UserRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Method to save the user
    public void saveUser(UserDetails charitylogin) {
    	
    	 String sql = "INSERT INTO charitylogin( Email, Password) VALUES(?, ? )";
        jdbcTemplate.update(sql, charitylogin.getEmail(), charitylogin.getPassword());
    }

   
	
}
