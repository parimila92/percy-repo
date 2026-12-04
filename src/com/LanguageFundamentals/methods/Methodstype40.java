package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype40{

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your fav sub:");
		char c =sc.next().charAt(0);
		
		 favouritesubj(c);
	}

     void favouritesubj(char c)
     {
    	   System.out.println("My fav subject is :"+c);
     }
}

