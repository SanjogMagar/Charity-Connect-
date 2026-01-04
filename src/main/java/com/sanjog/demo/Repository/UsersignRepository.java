package com.sanjog.demo.Repository;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.sanjog.demo.entity.Usercontact;
import com.sanjog.demo.entity.Usersign;

@Repository
public class UsersignRepository {
	  @Autowired
	    private JdbcTemplate jdbcTemplate;

	    // Method to save the user
	    public void saveUser(Usersign charitysign) {
	    	
	        String sql = "INSERT INTO charitysign(Email, Password) VALUES(?,?)";
	        jdbcTemplate.update(sql, charitysign.getEmail(), charitysign.getPassword());
	     
	    }

		
}
