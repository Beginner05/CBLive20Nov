package Lec5;

import java.util.Scanner;

public class Pattrn14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scn = new Scanner(System.in);
		System.out.println("enter the value");
		int n = scn.nextInt();
		int nsp = n - 1;
		int nst = 1;
		n = 2 * n - 1;
		for (int row = 0; row < n; row++) {
//			spaces
			for (int csp = 0; csp < nsp; csp++) {
				System.out.print("  ");
			}

//			stars
			for (int cst = 0; cst < nst; cst++) {
				System.out.print("* ");
			}
			System.out.println();
			if (row < n / 2) {
				nsp--;
				nst++;
			} else {
				nsp++;
				nst--;
			}
		}

	}

}
