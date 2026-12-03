package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype24 {

	void main(String[] args) {

		System.out.println("Main method started");

		// scanner class object creation
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		System.out.println("Enter your Mobile number:");
		long mb = sc.nextLong();
         		
		// calling method by passing the values
		getAge(age);
		MobilenoInfo(mb);		

	}

	void getAge(int age) {
		System.out.println("My age is :" + age);
	}

	void MobilenoInfo(long mb)
	{
		System.out.println("My Mobile number is:" +mb);
	}

}


