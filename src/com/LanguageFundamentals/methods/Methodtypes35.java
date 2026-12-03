package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtypes35 {

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your inter percentage:");
		float p=sc.nextFloat();
		 
		Percentageinfo(p);	
	}

     void Percentageinfo(float p)
     {
    	   System.out.println("My Percentage is:"+p);
     }
}

