package day1;


public class Methods {
	
	int id;
	String name;
	float salary;
	
	void sum(int id,String name,float salary)
	{
	id=id;
	name=name;
	salary=salary;
	}
	
	void display()
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println(salary);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Methods ME=new Methods();
		ME.sum(15,"deepak",11254);
		ME.display();

	}

}

