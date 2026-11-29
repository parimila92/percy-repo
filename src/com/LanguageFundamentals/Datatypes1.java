package com.LanguageFundamentals;

public class Datatypes1 {
	public static void main(String[] args) {
	  
		  String std_name= "parimila";
		  double marks =300.4578;
		  int total_marks= 700;
		  
		  int original_marks = (int)marks;
		  double rounded_marks= total_marks;
		 float percentage = (float) (marks/total_marks) * 100;
		 
		 System.out.println("student name is:" + std_name);
		 System.out.println("original marks is:" + original_marks);
		 System.out.println("rounded marks is:" + rounded_marks);
		 System.out.println("total marks  is:" + total_marks);
		 System.out.println("percentage  is:" + percentage);

	}

}
