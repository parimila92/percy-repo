package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype26 {

	void main(String[] args) {

		 System.out.println("Main method started");
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter your Adhar number:");
		 String Adn = sc.next();
		 System.out.println("Enter your Religion:");
		 String c = sc.next();
		 
		 //calling methods by passing the value
		 AdharInfo(Adn);
		 ReligionInfo(c);
		
	}	
	    void AdharInfo(String Adn)
	    {
	    	System.out.println("My Adhar Number is:" +Adn);
	    }
		void ReligionInfo(String c)
		{
			System.out.println("My Religion is:" +c);
		}	

	}





