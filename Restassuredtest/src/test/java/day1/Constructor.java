package day1;

public class Constructor {
	
	int id;
	String name;
	float salary;
	
	Constructor(int id,String name,float salary)
	{
	this.id=id;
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
		
		Constructor CE=new Constructor(15,"deepak",11254);
	CE.display();

	}

}

