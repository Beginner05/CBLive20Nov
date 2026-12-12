package Lec2;

public class Addmission {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int marks = 451;
		if (marks < 255) {
			System.out.println("Ni ho skta addmission ap jaao bye ");
		} else {
			if (marks <= 300) {
				System.out.println("aapko 5% schorlarship milegi");
			} else if (marks > 300 && marks <= 350) {
				System.out.println("apko milte h 10% scholarship");
			} else if (marks > 350 && marks <= 400) {
				System.out.println("apko milte h 25% scholarship");
			} else if (marks > 400 && marks <= 450) {
				System.out.println("70% scholarship milte h");
			} else if (marks > 450) {
				System.out.println("apko milte h 100% scholarship");
			}
			
		
		}
		System.out.println("Bye");
	}

}
