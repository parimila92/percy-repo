package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype27 {

	void main(String[] args) {

		 System.out.println("Main method started");
		 Scanner sc = new Scanner(System.in);
		
		// System.out.println("Enter your Religion:");
		// String c = sc.next();
		 System.out.println("Enter your Father's First Name:");
		 String fn = sc.next();
		 System.out.println("Enter your Father's Last Name:");
		 String ln = sc.next();	
		 System.out.println("Enter your Mother's first Name:");
		 String fn1 =sc.next();
		 System.out.println("Enter your Mother's Last Name:");
		 String ln1 =sc.next();

		 //calling methods by passing the value

		// ReligionInfo(c);
		 FatherFullName(fn,ln,fn1,ln1);
		
	}	

	    void FatherFullName(String fname, String lname,
	    		                String mfname, String mlname)
	    {
	    	  String fullname= fname + " " + lname;
	    	  System.out.println("My Father Fullname is:" + fullname);
	    	  String fullname2= mfname + " " + mlname;
	    	  System.out.println("My Mother Fullname is:" + fullname2);
	    }
		//void ReligionInfo(String c)
		//{
		//	System.out.println("My Religion is:" +c);
		//}	

	}






