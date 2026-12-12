package Lec5;
import java.util.Scanner;
public class Pattern10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner scn=new Scanner(System.in);
System.out.println("Enter the number of rows");
int n=scn.nextInt();
int nst=2*n-1;
int nsp=0;

for(int row=0;row<n;row++)
{
//	space
	for(int csp=0;csp<nsp;csp++)
	{
		System.out.print("  ");
	}
//	stars
	for(int cst=0;cst<nst;cst++)
	{
		System.out.print("* ");
	}
	System.out.println();
	nst=nst-2;
	nsp++;
}

	}

}
