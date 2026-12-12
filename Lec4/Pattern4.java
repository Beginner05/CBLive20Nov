package Lec4;

public class Pattern4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int nsp = 4; // nsp =number of spaces
						// nst=number of stars
		int nst = 1;

		for (int i = 0; i < n; i++) {
			for (int csp = 0; csp < nsp; csp++) {
				System.out.print(" ");
			}

			for (int cst = 0; cst < nst; cst++) {
				System.out.print("*");
			}
			System.out.println();
			nst++;
			nsp--;
		}
		
	}
	public static void fun()
	{
		System.out.println("Inside fun");
	}

}
