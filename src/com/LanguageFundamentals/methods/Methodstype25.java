package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype25 {

	void main(String[] args) {

		 System.out.println("Main method started");
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter your Adhar number:");
		 long Adn = sc.nextLong();
		 
		 getAdharinfo(Adn);
		
	}
		
		void getAdharinfo(long Adn)
		{
			System.out.println("My Full Adhar number is:" +Adn);
		}	

	}




