package Lec4;

public class Pattern6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int nst = 5;
		int nsp = 0;

		for (int i = 0; i < n; i++) {

//	space h phele
			for (int csp = 0; csp < nsp; csp++) {
				System.out.print("  ");
			}
//	stars h ab
			for (int cst = 0; cst < nst; cst++) {
				System.out.print("* ");
			}
			System.out.println();
			nsp = nsp + 2;
			nst--;
		}
		Pattern7.fun();
		Pattern7 p=new Pattern7();
		p.fun2();
	
sol();
	}
public static void sol()
{
	int arr[]= {1,2};
	sol2(arr);
	for(int val:arr)
	{
		System.out.print(val);
	}
	
}
public static void sol2(int arr[])
{
	arr[0]=40;
	arr[1]=50;

}
}