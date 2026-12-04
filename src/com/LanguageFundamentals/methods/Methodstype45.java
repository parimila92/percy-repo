package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype45{

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your favourite quote:");
		String q =sc.next();
		
		 favquote(q);
	}

     void  favquote(String q)
    	   {
    	   System.out.println("My favourite quote is: "+q);
    	   
    	    }
     }
