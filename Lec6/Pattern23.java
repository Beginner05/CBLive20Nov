package Lec6;
import java.util.Scanner;
public class Pattern23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scn=new Scanner(System.in);
		int n=scn.nextInt();
		int nst=1;
		int nsp=n-1;
		int i=0;
		while(i<n)
		{
//			space;
			for(int csp=0;csp<nsp;csp++)
			{
				System.out.print("  ");
			}
//			stars
			for(int cst=0;cst<nst;cst++)
			{
				System.out.print("1 ");
			}
			System.out.println();
			nsp--;
			nst+=2;
			i++;
		}
		
		
	}

}
