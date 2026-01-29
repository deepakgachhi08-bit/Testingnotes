package newmavenproj;

public class Constructors {
	
	
	int id;
	String name;
	float salary;
	
	Constructors(int id,String name,float salary)
	
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	void display()
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println(salary);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Constructors ME=new Constructors(150, "hello", 1475);
				ME.display();
		
		//Methods ME1=new Methods();
		//ME1.sum(100, "hellosdfdsf", 14);
		//ME1.display();

	}

}
