package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype30 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");

		float vc=vegcost();
		float nc=nonvegcost();
		float dc=dessertscost();

		double total_bill = vc+nc+dc;
		System.out.println("total bill is:" + total_bill);

	}

	float vegcost() {
		float vc;
		System.out.println("Enter your vegbill:");
		return vc = sc.nextFloat();
	}

	float nonvegcost() {
			float nc;
			System.out.println("Enter your non-vegbill:");
			return nc= sc.nextFloat();
	}
	float dessertscost() {
		float dc;
		System.out.println("Enter your dessertsbill:");
		return dc= sc.nextFloat();
	}
}