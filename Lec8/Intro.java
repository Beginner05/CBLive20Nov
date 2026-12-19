package Lec8;

public class Intro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 100;
		int b = 201;
		fun();
		System.out.println("fun se aagya ");
		System.out.println("Bye");
	}

	public static void fun() {
		int a = 10;
		int b = 20;
		int sum = a + b;
		System.out.println(a + b);
		int res = fun2();
		System.out.println(res);
		display();
		fun();
	}

	public static int fun2() {
		int a = 10;
		int b = 20;
		int c = a + b;
		int d = c * 10;
		return d;
	}

	public static void display() {
		System.out.println("Thank you ,please ,visit again");
	}
}
