package com.sanjog.demo.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import com.sanjog.demo.entity.Useropporu;

@Repository
public class OpporuRepository {

	 @Autowired
	    private JdbcTemplate jdbcTemplate;

	    // Method to save the user
	    public void saveUser(Useropporu opportunity) {
	    	
	    	 String sql = "INSERT INTO opportunity( Name, Email, Opportunity) VALUES(?, ?, ?)";
	        jdbcTemplate.update(sql,opportunity.getName(), opportunity.getEmail(), opportunity.getOpportunity());
	    }
}
