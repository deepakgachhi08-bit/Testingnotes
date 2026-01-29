package newmavenproj;

public class ConstructorPolymorphism {
	
	ConstructorPolymorphism(int a) 
	{
		System.out.println(a*a);
	}
	ConstructorPolymorphism(int a,int b) 
	{
		System.out.println(a+a);
	}
	ConstructorPolymorphism(float a,int b) 
	{
		System.out.println(a*b);
	}
	ConstructorPolymorphism(String a,float b) 
	{
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorPolymorphism ConPo=new ConstructorPolymorphism("Hello", 50);
		ConstructorPolymorphism ConPo1=new ConstructorPolymorphism(50, 80);
		

	}

}
