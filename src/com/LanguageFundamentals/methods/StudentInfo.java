package com.LanguageFundamentals.methods;

public class StudentInfo {

	 int result;
	void main(String[] args) {
		System.out.println("main  method started");
		    add(10,20);
	}

	 void add(int a,int b)
	 {
		  result=a+b;
		 System.out.println("sum is: "+result);
		 subtract(result,35);
	 }
	 void subtract(int a , int d)
	 {
		result=a-d;
	    System.out.println("substraction is: "+result);	    
        multiply(result,2);
	 }
	 void multiply(int c,int b)
	 {
		 result=c*b;
		 System.out.println("multiply is: "+result);
		 modulus(result,6);
	 }
	 void modulus(int e,int b)
	 {
		 result=e%b;
		 System.out.println("modulus is: "+result);

	 }	
	
}
