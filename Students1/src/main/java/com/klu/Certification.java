package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Certification {
	private int certId;
	private String certName;
	private String dateOfCompletion;
	
	public Certification() {
		this.certId=217;
		this.certName="Smart-India-Hackthon";
		this.dateOfCompletion="21-03-2007";
	}
	
	public int getId() {
		return certId;
	}
	
	public String getName() {
		return certName;
	}
	
	public String getDate() {
		return dateOfCompletion;
	}
}