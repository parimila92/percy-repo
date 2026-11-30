package com.LanguageFundamentals;

public class Datatypesdemo1 {

	public static void main(String[] args) {

	 byte b = 127;
	 System.out.println(b);
	    //// CE : Type mismatch: cannot convert from int to byte by default, RHS numeric
		/// values are int. int cannot convert byte, because int is 4 bytes where byte is
		/// 1 byte. But, Still if we want to store int value into byte, we must need to
		/// Type-cast -128 -127 -126 -125 .....0 1 2 3 4 ...... 127
		
		byte b1= (byte)128;    // explicit type casting ,must specify the target data type
		System.out.println(b1);
		
		short s = 32767;
		///CE : Type mismatch: cannot convert from int to short
		short s1 = (short) 32778;
		System.out.println(s1);
		
		int i = 2147483647;
		/// CE : The literal 2147483648 of type int is out of range 	
//		int i1 = 2147483648;
		int i1 = (int) 2147483648L;
		System.out.println(i1);
		
		long l = 2147483647;   // int can convert long : implicit type-casting no need to specify target data type
		long l1 = 9223372036854775807L;// maximum long value
		System.out.println(l);
		System.out.println(l1);
	/////more than long  9223372036854775807L this value 
	///we cannot not store it in long,we must need to choose 
	///BigInteger or BigDecimal which are Object Data Types.
	///	long l2 = 9223372036854775808L;
	
		float f = (float)45.879998222221457568;// F is Mandate
		float f2 = 7556786876565L;// int to float
		float f3 = 9223372036854775808776568.5675658745979F;
		System.out.println(f);
		System.out.println(f2);
		System.out.println(f3);
		
		float f1 = (float)45.8756546768676;  // cannot convert from double to float
		double d = 45.8756546768676D;// D is Optional
		System.out.println(f1);
		System.out.println(d);
		
		///char range is : 0 to 65535 
		char c = 'A';
		char c1 = 'B';
		///ASCII values can store it in char 
		///A-Z are 65 to 90 
		///a-z are 97 to 122
		char c2 = 88;
		char c3 = 90;
		System.out.println(c);
		System.out.println(c1);
		System.out.println(c3);
		
		int i3 = 'A';
		System.out.println(i3);
		
		boolean boo=true;
		boolean b4=false;
		
		System.out.println(boo);
		System.out.println(b4);
	
}
}