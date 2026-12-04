package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype35 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");
		
		char c=getGender();
		System.out.println("my gender is:"+c);
	}

	char getGender() {
		char c;
		System.out.println("Enter your gender:");
		c=sc.next().charAt(0);
        return c;
		

	}

}