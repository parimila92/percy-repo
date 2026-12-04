package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype38{

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your favourite movie:");
		String fm=sc.next();
		
		  Favmovie(fm);
	}

     void Favmovie(String fm)
     {
    	   System.out.println("My favourite movie name is:" +fm);
     }
}

