package Lec5;

import java.util.Scanner;

public class Pattern15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		int nst = n;
		int nsp = 0;
		n = 2 * n - 1;
		for (int i = 0; i < n; i++) {
//	space
			for (int csp = 0; csp < nsp; csp++) {
				System.out.print("  ");
			}
//	
			for (int cst = 0; cst < nst; cst++) {
				System.out.print("* ");
			}
			System.out.println();
			if (i < n / 2) {
				nst--;
				nsp += 2;
			} else {
				nst++;
				nsp -= 2;
			}
		}

	}

}
