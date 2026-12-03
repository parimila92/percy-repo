package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype29 {

	void main(String[] args) {

		 System.out.println("Main method started");
		 Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Religion:");
		 String c = sc.next();
		System.out.println("Enter your Maritual Status:");
		String ms= sc.next();
		System.out.println("Enter your Date of Birth:");
		String dob=sc.next();
		 	 
		 DateofBirth(dob);
		 MaritualInfo(ms);
	}	 
	
	    void DateofBirth(String dob)
	    {
	    	   System.out.println("My Date of Birth is:" +dob);
	    }
	    void MaritualInfo(String ms)
	    {
	    	   System.out.println("My maritual Status is:" +ms);
	    }
		 void ReligionInfo(String c)
		{
		System.out.println("My Religion is:" +c);
		}	

	
}
