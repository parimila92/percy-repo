package com.LanguageFundamentals.Operators;

import java.util.Scanner;

public class SwapNumbersBitwiseop {

	public static void main(String[] args) {

		  Scanner sc= new Scanner(System.in);
		  System.out.println("Enter first number before swaping:");
		  int a = sc.nextInt();
		  System.out.println("Enter secomd number before swaping:");
		  int b = sc.nextInt();
		  	  
		  a=a^b;
		  b=a^b;
		  a=a^b;
		  System.out.println(a);
		  System.out.println(b);		
				
	}



}
