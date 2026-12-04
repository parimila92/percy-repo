package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype313 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");

	    double mi=Monthincome();
	    double me=MonthExpense();

		double Totalmontlysaving = me-mi;
		System.out.println("total bill is:" + Totalmontlysaving);

	}

	double Monthincome() 
	{
		 double mi;
		System.out.println("Enter your monthly income:");
		return mi = sc.nextDouble();
	}

	double MonthExpense() {
			double me;
			System.out.println("Enter  your monthly expenses:");
			return me= sc.nextDouble();
	}

	}
