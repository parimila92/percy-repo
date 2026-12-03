package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype30 {

	void main(String[] args) {

		 System.out.println("Main method started");
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter your Favourite God:");
		 String fg= sc.next();
		 
	        Favgod(fg);
	}
		 void Favgod(String fg)
		{
		System.out.println("My Favourite god is:" +fg);
		}	
	
}