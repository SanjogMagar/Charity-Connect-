package com.sanjog.demo.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.sanjog.demo.Repository.ContactRepository;
import com.sanjog.demo.Repository.OpporuRepository;
import com.sanjog.demo.Repository.UserRepository;
import com.sanjog.demo.Repository.UsersignRepository;
import com.sanjog.demo.entity.UserDetails;
import com.sanjog.demo.entity.Usercontact;
import com.sanjog.demo.entity.Useropporu;
import com.sanjog.demo.entity.Usersign;




@Controller
public class HomeController {
	@Autowired
	private  UserRepository SanjogA; 
	@GetMapping("/") /* Decides URL of Web*/
	public String home() {
		return "index"; /* Links to index.html */
}
	@GetMapping("/homepage")
	public String homepage() {
		return "homepage";
		
	}
	
	  @GetMapping("/form")  /* New mapping for form page */
	    public String form(Model SanjogAA) {
		  SanjogAA.addAttribute("SanjogAAA", new UserDetails());
	        return "form"; /* Links to form.html */
	    }
	  
	  @GetMapping("/aboutus")
		public String aboutus() {
			return "aboutus";
			
		}
	  
	  @GetMapping("/Give Help")
		public String GiveHelp() {
			return "Give Help";
			
		}
	  
	  @GetMapping("/GET help")
		public String GEThelp() {
			return "GET help";
			
		}
	  
	  @GetMapping("/post")
		public String post() {
			return "post";
			
		}
	  
	  @GetMapping("/Instant Connect")
			public String InstantConnect() {
				return "Instant Connect";
				
			}
	  
	  @Autowired
		private OpporuRepository SanjogD ; 
	  
	  @GetMapping("/opporu")
	  public String opporu(Model SanjogAA) {
		  SanjogAA.addAttribute("SanjogAAAA", new Useropporu());
	        return "opporu"; /* Links to form.html */
	    }
	  
	  @PostMapping("/submitopporu")
	  public String submitopporu(@ModelAttribute Useropporu Sanjog,Model model) {
		  SanjogD.saveUser(Sanjog);
		  model.addAttribute("message","User Added Successfully ");
		  return "result";
	  }
	  
	  
	 
	  
	  
	  
	  @GetMapping("/Donate")
		public String Donate() {
			return "Donate";
			
		}
	  
	  
	  

		@Autowired
		private  ContactRepository SanjogC ; 
		
	  @GetMapping("/Contact")
	  public String Contact(Model SanjogAA) {
		  SanjogAA.addAttribute("SanjogAAAA", new Usercontact());
	        return "Contact"; /* Links to form.html */
	    }
	  
	  @PostMapping("/submitcontact")
	  public String submitcontact(@ModelAttribute Usercontact Sanjog,Model model) {
		  SanjogC.saveUser(Sanjog);
		  model.addAttribute("message","User Added Successfully ");
		  return "result";
	  }
	  
	  
	  
	  
	  
	  
	  @GetMapping("/charitylogin")  /* New mapping for form page */
	    public String charitylogin(Model SanjogAA) {
		  SanjogAA.addAttribute("SanjogAAA", new UserDetails());
	        return "charitylogin"; /* Links to form.html */
	    }
	  
	  
	  @PostMapping("/submitForm")
	  public String submitForm(@ModelAttribute UserDetails Sanjog,Model model) {
		  SanjogA.saveUser(Sanjog);
		  model.addAttribute("message","User Added Successfully ");
		  return "result";
	  }
	  
	  
		@Autowired
		private  UsersignRepository SanjogB ; 
	  
	  @GetMapping("/charitysign")  /* New mapping for form page */
	    public String charitysign(Model SanjogAA) {
		  SanjogAA.addAttribute("SanjogAAAA", new UserDetails());
	        return "charitysign"; /* Links to form.html */
	    }
	  
	  
	  @PostMapping("/submit")
	  public String submit(@ModelAttribute Usersign Sanjog,Model model) {
		  SanjogB.saveUser(Sanjog);
		  model.addAttribute("message","User Added Successfully ");
		  return "result";
	  }
	  
	  
	  
	  
	
	  
	  @GetMapping("/result")  /* New mapping for form page */
	    public String result() {
	        return "result"; /* Links to form.html */
	    }
	  
	 

	  
	  
	 

	 
	 
	  
	  
	  
	
}


