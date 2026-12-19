package Lec8;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a = 10;
		int b = 20;
		int sum = a + b * 10;
		System.out.println(sum);
		fun();
		System.out.println("bye from main");
	}

	public static void fun() {
		System.out.println("Hello ji");
		int c = 90;
		int d = 20;
		int res = fun2();
		System.out.println(res + d);
		System.out.println("bye from fun");
	}

	public static int fun2() {
		int d = 90;
		int c = 0;
		return c + d * 10;
	}

}
