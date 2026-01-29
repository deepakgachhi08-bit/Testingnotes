package newmavenproj;

interface C
{
	int a=20;
	void m1();
}
interface B
{
	int b=35;
	void m2();
}
/*class C
{
	int c=45;
	void m3()
	{
		System.out.println(c);
		
	}
}*/
public class abstractionwithinterface implements C,B{
 
	public void m1()
	{
		System.out.println(a);
	}
	public void m2()
	{
	System.out.println(b);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		abstractionwithinterface EE = new abstractionwithinterface();
		EE.m1();
		EE.m2();
		//EE.m3();
	}
 
}
 
