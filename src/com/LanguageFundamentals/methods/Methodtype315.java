package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype315 {

  double marks = 4600.00;
  int total_subj= 7;

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");

		double s1 = sem1();
		double s2 = sem2();
		double s3 = sem3();
		double s4 = sem4();
		double s5 = sem5();
		double s6 = sem6();
		double s7 = sem7();
		double s8 = sem8();

		double Totalmarks = s1 + s2 + s3 + s4 + s5 + s6 + s7 + s8;
		double percentage = marks / Totalmarks * 100;
		double average= Totalmarks/total_subj;
		System.out.println("total avaerage:" + average);
		System.out.println("total b.tech persentage is:" + percentage);

	}

	double sem1() {
		System.out.println("Enter sem1 marks:");
		return sc.nextDouble();
	}

	double sem2() {
		System.out.println("Enter sem2 marks:");
		return sc.nextDouble();
	}

	double sem3() {

		System.out.println("Enter  sem3 marks:");
		return sc.nextDouble();
	}

	double sem4() {

		System.out.println("Enter  sem4 marks:");
		return sc.nextDouble();
	}

	double sem5() {

		System.out.println("Enter  sem5 marks:");
		return sc.nextDouble(); 
	}

	double sem6() {

		System.out.println("Enter  sem6 marks:");
		return sc.nextDouble();
	}

	double sem7() {

		System.out.println("Enter  sem7 marks:");
		return sc.nextDouble();
	}

	double sem8() {

		System.out.println("Enter  sem8 marks:");
		return sc.nextDouble();
	}
}