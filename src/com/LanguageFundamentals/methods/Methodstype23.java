package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype23 {

	void main(String[] args) {

		System.out.println("Main method started");

		// scanner class object creation
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
        System.out.println("Enter your Gender:");
        char ch = sc.next().charAt(0);
		
		// calling method by passing the values
		getAge(age);
		genderInfo(ch);

	}

	void getAge(int age) {
		System.out.println("My age is :" + age);
	}

	void genderInfo( char ch)
	{
		System.out.println("My Gender is:" +ch);
	}

}

