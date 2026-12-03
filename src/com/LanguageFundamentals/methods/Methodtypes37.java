package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtypes37{

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your clg name:");
		String cn=sc.next();
		 
		clginfo(cn);	
	}

     void clginfo(String cn)
     {
    	   System.out.println("My college name is:" +cn);
     }
}
