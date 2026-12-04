package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype36 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");
		
		long mb=getmobileno();
		System.out.println("my mobileno is:"+mb);
	}

	long getmobileno() {
		long mb;
		System.out.println("Enter your mobile:");
	    mb=sc.nextLong();
        return mb;
		

	}

}