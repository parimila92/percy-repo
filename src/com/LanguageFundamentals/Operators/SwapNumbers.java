package com.LanguageFundamentals.Operators;

import java.util.Scanner;

public class SwapNumbers {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter first number:");
		 int a = sc.nextInt();
		// System.out.println(a);
		System.out.println("enter second number:");
		 int b = sc.nextInt();
		// System.out.println(b);
//		int c=a; // using temporary variable
//		 a=b;
//		 b=c;
//	 System.out.println(a);
//	 System.out.println(b);
	  System.out.println("first number before swaping:"+a);
	  System.out.println("second number before swaping:"+b);
	       a=(a+b); // (10+20)=30
	       b=a-b; // 30-20=10
	       a=a-b; // a is stroing the b value
	  System.out.println("first number after swaping:"+a);
	  System.out.println("second number after swaping:"+b);
		    
	}

	
	
	
	
}
