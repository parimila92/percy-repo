package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype22 {

	void main(String[] args) {

		System.out.println("Main method started");

		// scanner class object creation
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		System.out.println("Enter your Height:");
		float h = sc.nextFloat();
		System.out.println("Enter your weight:");
		double w = sc.nextDouble();
		
		// calling method by passing the values
		getAge(age);
		HeightAndWeightInfo(h, w);

	}

	void getAge(int age) {
		System.out.println("My age is :" + age);
	}

	void HeightAndWeightInfo(float h, double w) {
		System.out.println("My Height is:" + h);
		System.out.println("My Weight is:" + w);
	}

}
