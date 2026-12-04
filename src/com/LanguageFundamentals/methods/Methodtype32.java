package com.LanguageFundamentals.methods;
import java.util.Scanner;

public class Methodtype32 {
	
    Scanner sc=new Scanner(System.in);
    void main() {
    	 System.out.println("Main  method started");
    	 
      String s=getName();  // method calling tht we will storing in the variable
      System.out.println("My name is:"+s);   // printing the variable
		
	}
    
    String getName()    // creating method 
    {
    	  String s="";      // intializing the variable
    	  System.out.println("Enter your name:");
    	  s=sc.next();      //scanning the input using sc methods and storing in variable(s)
    	  return s;         // method returning the stored value stored in variable
    }

}
