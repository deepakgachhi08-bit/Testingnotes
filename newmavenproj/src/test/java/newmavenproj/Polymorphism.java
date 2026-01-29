package newmavenproj;

public class Polymorphism {
	
	void sum(int a) 
	{
		System.out.println(a*a);
	}
	void sum(int a,int b) 
	{
		System.out.println(a+a);
	}
	void sum(float a,int b) 
	{
		System.out.println(a*b);
	}
	void sum(String a,float b) 
	{
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Polymorphism po=new Polymorphism();
		po.sum("Hi", 10);
		po.sum(50);
		po.sum(50, 70);

	}

}
