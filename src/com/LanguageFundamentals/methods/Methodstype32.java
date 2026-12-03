package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype32 {

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Favourite God:");
		String fg = sc.next();
		System.out.println("Enter your Favourite sport:");
		String fs = sc.next();

		Favgod(fg);
		FavSport(fs);
	}

	void FavSport(String fs) {
		System.out.println("My Favourite sport is:" + fs);
	}

	void Favgod(String fg) {
		System.out.println("My Favourite god is:" + fg);
	}

}
