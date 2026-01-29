package newmavenproj;

public class Refrencevariables {
	
	int id;
	String name;
	float salary;
	
	void display()
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println(salary);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Refrencevariables RE=new Refrencevariables();
		RE.id=15;
		RE.name="Deepak";
		RE.salary=12121321;
		RE.display();
		
		Refrencevariables RE1=new Refrencevariables();
		RE1.id=123;
		RE1.name="Deek";
		RE1.salary=11321;
		RE1.display();

	}

}
