package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodtype39 {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("Main  method started");

		float b = bilogymarks();
		float h = hindimarks();
		float t = telugumarks();
		float m = mathmarks();
		float p = physicsmarks();
		float s = socialmarks();

		double total_percent = b + h + t + m + p + s;
		System.out.println("total percentage of a student:" + total_percent);

	}

	float bilogymarks() {
		float b;
		System.out.println("Enter your bilogy percentage:");
		return b = sc.nextFloat();
	}

	float hindimarks() {
		float h;
		System.out.println("Enter your hindi percentage:");
		return h = sc.nextFloat();
	}

	float telugumarks() {
		float t;
		System.out.println("Enter your telugu percentage:");
		return t = sc.nextFloat();
	}

	float mathmarks() {
		float m;
		System.out.println("Enter your maths percentage:");
		return m = sc.nextFloat();
	}

	float physicsmarks() {
		float p;
		System.out.println("Enter your physics percentage:");
		return p = sc.nextFloat();
	}

	float socialmarks() {
		float s;
		System.out.println("Enter your social percentage:");
		return s = sc.nextFloat();
	}
}
