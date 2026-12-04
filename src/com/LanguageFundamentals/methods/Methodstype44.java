package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype44{

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Is your hostel food good:");
		Boolean b =sc.nextBoolean();
		
		 hostelfoodinfo(b);
	}

     void  hostelfoodinfo(boolean b)
    	   {
    	   System.out.println("My hostelfood is: "+b);
    	   
    	    }
     }

