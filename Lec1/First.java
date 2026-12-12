package Lec1;

public class First {


public static void main(String args[])
{
	First f=new First();
	f.test();
}

public void test()
{
	second s=new second();
	System.out.println(s);
}

class second{
	int a=10;
	int b=20;
	public String toString()
	{
		return "hello Raghav";
	}
	
}

	
}

