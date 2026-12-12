package Lec3;

public class PreorPost {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//int a=20;
//int b=a++;
//int c=b++ +a++ +b++ +a++;
//int d=c++ +a++ +b++ ;
//
//System.out.println(a);
//System.out.println(b);
//System.out.println(d);
//System.out.println(c);
//
//		int a=10;
//		int b=++a;
//		int c=++b + ++a +a++ +b++;
//		System.out.println(a);
//		System.out.println(b);
//		System.out.println(c);

		
//		int a=10;
//		int b=a--;
//		int c=a++ +b-- + ++a +--b;
//		
		
		int a=10;
		int b=--a +10;
		int c= a++ +--a +--b +10 +b++ +a--;
		int d=c +c++ +a-- +b++ + ++c + ++b +c +a--;
		int res=--d - c--;
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(res);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	
	}

}
