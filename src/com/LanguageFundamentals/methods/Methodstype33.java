package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class Methodstype33 {

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Favourite God:");
		String fg = sc.next();
		System.out.println("Enter your Favourite sport:");
		String fs = sc.next();
		System.out.println("Enter Your E-Mail id:");
        String mi=  sc.next();
        
        MailInfo(mi);
		Favgod(fg);
		FavSport(fs);
	}
	void MailInfo(String mi)
	{
		System.out.println("My Mail-id is:"+mi);
	}
	void FavSport(String fs) {
		System.out.println("My Favourite sport is:" + fs);
	}

	void Favgod(String fg) {
		System.out.println("My Favourite god is:" + fg);
	}

}
