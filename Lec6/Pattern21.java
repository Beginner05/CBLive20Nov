package Lec6;

import java.util.Scanner;

public class Pattern21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the row");
		int n = scn.nextInt();
		int nst = 1;
		int nsp = n * 2 - 3;
		int i = 0;
		while (i < n) {
//		stars
			for (int cst = 0; cst < nst; cst++) {
				System.out.print("* ");
			}
//		space;
			for (int csp = 0; csp < nsp; csp++) {
				System.out.print("  ");
			}
//		
			
			
			for (int cst = 0; cst < nst; cst++) {
			
				if(cst==0&&i==n-1)
					{
					continue;
					}
				System.out.print("* ");
			
			}
			System.out.println();
			nst += 1;
			nsp -= 2;
			i++;
		}
	}

}
