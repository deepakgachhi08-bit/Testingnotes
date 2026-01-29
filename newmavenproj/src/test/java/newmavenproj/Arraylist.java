package newmavenproj;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList Al=new ArrayList();
		Al.add(100);
		Al.add("Hello");
		Al.add(null);
		Al.add(55.5f);
		Al.add(false);
		Al.add(true);
		
		System.out.println(Al);
		
		Al.add("deepak");
		System.out.println(Al.get(5));
		

	}

}
