package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype34 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");
		
		float f=getheight();
		System.out.println("my height is:"+f);
	}

	float getheight() {
		float f;
		System.out.println("Enter your height:");
		f=sc.nextInt();
        return f;
		

	}

}