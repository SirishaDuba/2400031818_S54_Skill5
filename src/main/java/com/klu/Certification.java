package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Certification {
	 private int id = 101;
	    private String name = "Java Full Stack";
	    private String dateOfCompletion = "10-Feb-2026";

	    public Certification() {
	        System.out.println("Certification Object Created");
	    }

	    @Override
	    public String toString() {
	        return "Certification [id=" + id +
	                ", name=" + name +
	                ", dateOfCompletion=" + dateOfCompletion + "]";
	    }

}
