package com.LanguageFundamentals;

import java.math.BigInteger;
import java.math.BigDecimal;

class Dog
{
	String name;
}

public class Datatypesdemo3 {
	public static void main(String[] args) {

// Wrapper Object Data Types
//	Auto-Boxing : java 1.5 version 
	Integer i1 = 100;// Primitive can convert to Wrapper Object Data Types.
//	Integer i1 = Integer.valueOf(100);// Before Java 1.5
	int i2 = i1;// Converting Wrapper Object Data Type value to Primitive Data Type :
				// Auto-Unboxing
//	int i2 = i1.intValue();//Before Java 1.5 version
//	-128 to 127 --> 
//	Wrapper Objects can Store it in same memory if the Range is -128 to 127 will consider as Wrapper cache.
//	If it is more than that, it creates a new memory address.
//	So, i3 & i4 is using same memory 
//	i5 & i6 are using Different memory.
//	Note : == operator will check only addresses on the Objects.
//		   == operator will check values when the data is primitive.
	
	Integer i3 = 100;
	Integer i4 = 100;
	Integer i5 = 200;
	Integer i6 = 200;

	Character c1 = 'C';
	Boolean b1 = true;
	
// pre-defined normal object data types
	String s1="percy"; // string literal
	String s2= new String("my love");   // string object
	
//Type mismatch: cannot convert from String to StringBuffer, 
//new to create objects for converting normal literals to predefined object data types
//  StringBuffer s3="vcube";
	StringBuffer s4=new StringBuffer("vcube");
	
//Type mismatch: cannot convert from String to StringBuilder	
//  StringBuilder sb2="gud mrng";
	StringBuilder sb1 = new StringBuilder("Good Morning!!");
	
//	BigInteger bi2= 300; //Type mismatch: cannot convert from int to BigInteger
	String s3 = new String();
	
	BigInteger bi1 = new BigInteger("1006545686567585787576587755776578575865675765765875");
	BigInteger bi2 = new BigInteger("1006545686567585787576587755776578575865675765765875");

	BigDecimal bd1 = new BigDecimal("1564564758235533463443343344634.6456456578676845457565645647");
	BigDecimal bd2 = new BigDecimal("1564564758235533463443343344634.6456456578676845457565645647");

//	BigDecimal bd3= 2434;  //type mismatch: cannot convert from int to BigDecimal
	 BigDecimal bd3=new BigDecimal(236);
	 
//	  Dog d1="puppy"; //Type mismatch: cannot convert from String to Dog
	  Dog d=new Dog();
	  
	 System.out.println(i1);
	 System.out.println(i2);
	 System.out.println(c1);
	 System.out.println(s1);
	 System.out.println(s2);
	 System.out.println(sb1);
	 System.out.println(b1);
	 System.out.println(s4);
	 System.out.println(bi1);
	 System.out.println(bi2);
	 System.out.println(bd1);
	 System.out.println(bd2);
	 System.out.println(bd3);
	 System.out.println(d);		
	}
}
