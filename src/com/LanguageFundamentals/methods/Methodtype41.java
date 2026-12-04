package com.LanguageFundamentals.methods;
//iv) With Return type + WIth Parameters
import java.util.Scanner;

//WAP to cal current bill 
public class Methodtype41 {

	void main() {
		System.out.println("main method started ");

	     Scanner sc=new Scanner(System.in);
	     System.out.println("Enter units consumed:");
	     int units =sc.nextInt();
		double total_bill= Cal_Billinfo(units);
		 System.out.println("total bill amount:"+total_bill);
	}
	double Cal_Billinfo(int units) 
	{
		double bill=0.0;
		if(units<=100)
		{
			bill=units*2;
		}else
		{
			bill=units*5;
		}
		return bill;
	}
}
