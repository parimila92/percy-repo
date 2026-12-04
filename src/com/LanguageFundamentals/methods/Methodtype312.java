package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype312 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");

	    float gs=grosssal();
		float ti=taxinfo();
		float pf=getpf();
		float od=otherDeductions();

		double finalsalary = (gs-ti-pf-od);
		System.out.println("total bill is:" + finalsalary);

	}

	float grosssal() {
		float gs;
		System.out.println("Enter your gross salary:");
		return gs = sc.nextFloat();
	}

	float taxinfo() {
			float ti;
			System.out.println("Enter  your taxamount:");
			return ti= sc.nextFloat();
	}
	float getpf() {
		float pf;
		System.out.println("Enter your pf amount:");
		return pf= sc.nextFloat();
	}
	float otherDeductions() {
		float od;
		System.out.println("Enter your other deductions amount:");
		return od= sc.nextFloat();
	}
}
