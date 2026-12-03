package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype21 {

 void main(String[] args) {
	 
		System.out.println("Main method started");
		
		// scanner class object creation
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		System.out.println("Enter your first name:");
		String fn = sc.next();
		System.out.println("Enter your last name:");
		String ln= sc.next();

		
		// calling method by passing the values
		getAge(age);
		FullNameInfo(fn,ln);
	}

 
     void getAge(int age)
     {
    	    System.out.println("My age is :"+ age);
     }
	
	void FullNameInfo(String fname, String lname) 
	{
		String fullname = fname + " " + lname;
		System.out.println("My full name is:"+ fullname);
	}
	
}
	
	
	
	
	
	
	
	
	

