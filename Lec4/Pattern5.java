package Lec4;

public class Pattern5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int nsp = 0;
		int nst = 5;

		for (int i = 0; i < n; i++) {

//	sbse phele space 
			for (int csp = 0; csp < nsp; csp++) {
				System.out.print("  ");
			}
//	stars print krna h 
			for (int cst = 0; cst < nst; cst++) {
				System.out.print("* ");
			}

			System.out.println();
			nst--;
			nsp++;

		}
	}

}
