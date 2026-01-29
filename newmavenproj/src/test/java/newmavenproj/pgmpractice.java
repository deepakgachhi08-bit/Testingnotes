package newmavenproj;

import java.util.Arrays;

public class pgmpractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		String str1="listen";
		String str2="yes";
		
		char[] arr1=str1.toCharArray();
		char[] arr2=str2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		boolean result=Arrays.equals(arr1, arr2);
		
		System.out.println(result ? "Anagram":"Not Anagram");
				
	}
}
