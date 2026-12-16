package Lec7;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scn = new Scanner(System.in);
		int multi = 1;
		int ans = 0;
		int n = scn.nextInt();
		while (n > 0) {
			int rem = n % 2;
			ans = ans + rem * multi;
			multi = multi * 10;
			n = n / 2;
		}
		System.out.println(ans);
	}

}
