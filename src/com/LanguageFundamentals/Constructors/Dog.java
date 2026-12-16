package com.LanguageFundamentals.Constructors;

// super: to invoke parent class data members and methods.

// parent or base class
public class Dog {
	String breed = "null";
	int age = 5;

	public static void main(String[] args) {
		System.out.println("dog class main method staretd ");

		System.out.println("dog class main method ended ");
	}

}

// child or derived class
class Animal extends Dog {
	String breed = "german shepehered";
	int age = 4;

	public static void main(String[] args) {
		System.out.println("animal class main method started ");
		Animal a = new Animal();
		a.dogInfo();

		// Cannot use super in a static context
		// Cannot use this in a static context
		// System.out.println("Breed of the Dog : " + super.breed);
		// System.out.println("Age of the DOg : " + super.age);
		// System.out.println("-----------------child-----------");
		// System.out.println("Breed of the Dog : " + this.breed);
		// System.out.println("Age of the DOg : " + this.age);

		System.out.println("animal  class main method ended");
	}

	void dogInfo() {
		System.out.println("Breed of the Dog : " + super.breed);
		System.out.println("Age of the DOg : " + super.age);
		System.out.println("-----------------child-----------");
		System.out.println("Breed of the Dog : " + this.breed);
		System.out.println("Age of the DOg : " + this.age);
	}
}
