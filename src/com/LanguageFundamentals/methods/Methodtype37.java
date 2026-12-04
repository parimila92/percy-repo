package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype37{

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");
		
		String db=getdob();
		System.out.println("my bod is:"+db);
	}

	String getdob() {
		String db;
		System.out.println("Enter your dob:");
	    db=sc.next();
        return db;
		

	}

}
