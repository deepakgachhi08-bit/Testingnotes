import java.util.Scanner;

public class StringReverse2 {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int x, y,z;
	      System.out.println("Enter x and y");
	      Scanner in = new Scanner(System.in);
	   
	      x = in.nextInt();
	      y = in.nextInt();
	   
	      System.out.println("Before Swapping\nx = "+x+"\ny = "+y);
	   
	      z=x;
	      x=y;
	      y=z;
	   
	      System.out.println("After Swapping without third variable\nx = "+x+"\ny = "+y);
	   
		
	}

}
