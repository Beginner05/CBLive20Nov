package Lec7;

import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();
		int multi = 1;
		int ans = 0;
		while (n >0) {
			int rem = n % 10;
			System.out.println(n);
			ans = ans + rem * multi;
			n = n / 10;
			multi = multi * 2;
		}
		System.out.println(ans);
	}

}
