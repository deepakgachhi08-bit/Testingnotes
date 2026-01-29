package newmavenproj;

class Bank
{
	double roi()
	{
		return(0);
	}
}

class ICICI extends Bank
{
	double roi()
	{
		return(8.5);
	}
}

class Punjab extends Bank
{
	double roi()
	{
		return(9.5);
	}
}

public class methodoverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ICICI ic=new ICICI();
		System.out.println(ic.roi());

	}

}
