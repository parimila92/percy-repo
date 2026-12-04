package com.LanguageFundamentals.methods;

import java.util.Scanner;
// with return type+no arguments
public class Methodtype311 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");

		int eid=getempid();
		System.out.println("total percentage of a student:" + eid);

	}

	int getempid() {
		int eid;
		System.out.println("Enter your empid:");
		return eid = sc.nextInt();
	}
}
	
	
	
	
	
	
