package com.LanguageFundamentals;

public class Datatypes2 {

	Byte b;
	Short s;
	Integer i;
	Long l;
	Float f;
	Double d;
	Character c;
	Boolean b1;
// converting wrapper object to primitive object types using object reference variable
	
	public static void main(String[] args) {
		 Datatypes2 t1=new Datatypes2();
		 
		 t1.b=10;
		 byte b1= t1.b;
		 System.out.println(t1.b);
		 t1.s =27;
		short s1=t1.s;
		System.out.println(t1.s);
		  t1.i= 55;
		 int i1=t1.i; 	
		System.out.println(t1.i);
		   t1.l=3948747L;
		   long l1= t1.l;
		System.out.println(t1.l);
		    t1.f= 67.832f;
		   float f1=t1.f;
		System.out.println(t1.f);
		    t1.d= 123.57899367759362356;
		    double d1= t1.d;
		System.out.println(t1.d);
		     t1.c='P';
		    char c1=t1.c;
		System.out.println(t1.c);
		      t1.b1=true;
		    boolean b2=t1.b1;
		System.out.println(t1.b1);		    
	}

}
