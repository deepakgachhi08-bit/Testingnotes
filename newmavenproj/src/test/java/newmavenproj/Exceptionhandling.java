package newmavenproj;

public class Exceptionhandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a=100;
		String s=null;
		int b[]= {1,2};
		
		try
		{
		System.out.println(a/0);
		}
		catch(Exception e)
		{
			System.out.println("There is error in 13th line");
		}
		
		try
		{
		System.out.println(b[10]);
		}
		catch(Exception e)
		{
			System.out.println("There is error in 22 line");
		}
		finally
		{
			System.out.println("Execute this");
		}
}}
