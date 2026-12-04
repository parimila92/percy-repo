package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype33 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");
		int a = getAge();
		System.out.println("My age is:" + a);
	}

	int getAge() {
		int a = 0;
		System.out.println("Enter your age:");
		a = sc.nextInt();
		return a;

	}

}