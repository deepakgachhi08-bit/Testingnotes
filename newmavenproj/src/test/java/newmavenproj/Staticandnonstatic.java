package newmavenproj;

public class Staticandnonstatic {
	
	int a=10;
	static int b=20;
	
	static void m1()
	{
		System.out.println(b);
	}
	
	//static variable to non static method
	void m2()
	{
		System.out.println(b);
	}
	
	//non static method to non static variable
	static void m3()
	{
		System.out.println(b);
	}
	//static method cannot access non static variable
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		m1();

	}

}
