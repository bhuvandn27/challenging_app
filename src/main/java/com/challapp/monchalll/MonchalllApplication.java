package com.challapp.monchalll;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
// thhis is java file consits of main method which responsible for exeuting the spring web application
@SpringBootApplication
public class MonchalllApplication {

    private final Challengeservie challengeservie;

    MonchalllApplication(Challengeservie challengeservie) {
        this.challengeservie = challengeservie;
    }

	public static void main(String[] args) {


        SpringApplication.run(MonchalllApplication.class, args);

        
	}
	
}
