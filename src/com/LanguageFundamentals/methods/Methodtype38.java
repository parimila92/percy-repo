package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype38 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");

		int b = bilogymarks();
		int h = hindimarks();
		int t = telugumarks();
		int m = mathmarks();
		int p = physicsmarks();
		int s = socialmarks();

		int total_marks = b + h + t + m + p + s;
		System.out.println("total marks of a student:" + total_marks);

	}

	int bilogymarks() {
		int b;
		System.out.println("Enter your bilogy marks:");
		b = sc.nextInt();
		return b;
	}

	int hindimarks() {
		int h;
		System.out.println("Enter your hindi marks:");
		h = sc.nextInt();
		return h;
	}

	int telugumarks() {
		int t;
		System.out.println("Enter your telugu marks:");
		t = sc.nextInt();
		return t;
	}

	int mathmarks() {
		int m;
		System.out.println("Enter your maths marks:");
		m = sc.nextInt();
		return m;
	}

	int physicsmarks() {
		int p;
		System.out.println("Enter your physics marks:");
		p = sc.nextInt();
		return p;
	}

	int socialmarks() {
		int s;
		System.out.println("Enter your social marks:");
		s = sc.nextInt();
		return s;
	}
}
