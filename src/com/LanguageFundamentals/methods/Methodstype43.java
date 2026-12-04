package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype43{

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your first mobile number:");
		long mb =sc.nextLong();
		
		 firstmobileno(mb);
	}

     void  firstmobileno(long mb)
     {
    	   System.out.println("My first mobile number is :"+mb);
     }
}