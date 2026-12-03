package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype34 {

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your 10th percentage:");
		double p=sc.nextDouble();
		 
		PercentInfo(p);	
	}

     void PercentInfo(double p)
     {
    	   System.out.println("My Percentage is:"+p);
     }
}
