package com.LanguageFundamentals.Operators;

import java.util.Scanner;

public class Evenoddbitwise {

	public static void main(String[] args) {
		
		 Scanner sc =new Scanner(System.in);
		 System.out.println("Enter a value:");
		 int a = sc.nextInt();

		 if((a & 1)==0){
			 System.out.println("Given a value is even number");
		 }
		 else
			{
			 System.out.println("Given a value is odd number");
 
			}
			 
		 }	 
		 
	}


