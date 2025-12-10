// MessageController.java
package com.infy.api;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // allow frontend requests
public class MessageController {

    @GetMapping("/message")
    public String handleMessage() {
    	return "Hi Hritik your Project Deployment succeded !!";
    }
    	
    	


}
