package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype41{

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your fav overall percentage:");
		float f1 =sc.nextFloat();
		
		 favouritepercent(f1);
	}

     void favouritepercent(float f1)
     {
    	   System.out.println("My fav overall percentage is :"+f1);
     }
}