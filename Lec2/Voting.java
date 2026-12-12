package Lec2;

public class Voting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = 38;

		if (age < 18) {
//	iska mtlb vote nhi kr skta 
			System.out.println("Vote nhi ho skta mere bhai");
		} else {

			if (age >= 18 && age <= 30) {
				System.out.println("Go to gate no 1");

			} else if (age >= 31 && age <= 55) {
				System.out.println("Go to gate no 2");
			} else {
				System.out.println("go to gate no 3");
			}
//	vote kr skta hun
		}

	}

}
