package com.LanguageFundamentals.methods;
//iv) With Return type + WIth Parameters
import java.util.Scanner;

//WAP to cal current bill 
public class Methodtype42 {

	void main() {
		System.out.println("main method started ");

	     Scanner sc=new Scanner(System.in);
	     System.out.println("Enter your age:");
	     int age =sc.nextInt();
		boolean b2= voteEligible(age);
		 System.out.println("eligible or not:"+b2);
	}
	boolean voteEligible(int age)
	{   
		
		if(age<18)
		{
			System.out.println("sorry! you are not eligible for vote");
			return false;
		}else
		{
			System.out.println("you are eligible for vote");
			return true;
		}
		
	}
}
