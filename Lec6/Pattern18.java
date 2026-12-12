package Lec6;

import java.util.Scanner;

public class Pattern18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the rows ");
		int n = scn.nextInt();
		int nst = 1;
		int nsp = n / 2;
		int i = 0;
		while (i < n) {
//			space;
			for (int csp = 0; csp < nsp; csp++) {
				System.out.print("  ");
			}
//			stars
			for (int cst = 0; cst < nst; cst++) {
				System.out.print("* ");
			}

			System.out.println();
			if (i < n / 2) {
				nst += 2;
				nsp--;
			} else {
				nst -= 2;
				nsp += 1;
			}
			i++;
		}

	}

}
