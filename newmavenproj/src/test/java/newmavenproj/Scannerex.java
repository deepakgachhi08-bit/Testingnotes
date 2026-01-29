package newmavenproj;

import java.util.Scanner;

public class Scannerex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner myobj=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=myobj.nextInt();
		System.out.println("number is "+a);
		Scanner myobj1=new Scanner(System.in);
		System.out.println("Enter the name");
		
		
		String s=myobj1.nextLine();
		
		System.out.println("name is "+s);

	}

}
