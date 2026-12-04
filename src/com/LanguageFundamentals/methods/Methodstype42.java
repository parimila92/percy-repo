package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype42{

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your fav integer:");
		int i1 =sc.nextInt();
		
		 favouriteinteger(i1);
	}

     void favouriteinteger(int i1)
     {
    	   System.out.println("My fav integer is :"+i1);
     }
}
