package com.LanguageFundamentals.methods;

import java.util.Scanner;

// no return type with parameters
public class Methodstype31 {

	void main(String[] args) {

		 System.out.println("Main method started");
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter your Favourite God:");
		 String fg= sc.next();
		 System.out.println("Enter your Lucky number:");
		 int ln = sc.nextInt();
		  LuckyNo(ln);
	      Favgod(fg);
	}
	    void LuckyNo(int ln)
		{
		System.out.println("My Lucky number is:" +ln);
		}
		 void Favgod(String fg)
		{
		System.out.println("My Favourite god is:" +fg);
		}	
	
}