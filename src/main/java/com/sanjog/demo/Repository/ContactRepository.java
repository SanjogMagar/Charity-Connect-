package com.sanjog.demo.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.sanjog.demo.entity.Usercontact;




@Repository
public class ContactRepository {

	 @Autowired
	    private JdbcTemplate jdbcTemplate;

	    // Method to save the user
	    public void saveUser(Usercontact contact) {
	    	
	    	 String sql = "INSERT INTO contact( Name, Email, Text) VALUES(?, ?, ?)";
	        jdbcTemplate.update(sql,contact.getName(), contact.getEmail(), contact.getText());
	    }
}
