package stringClassProgram;

import java.util.Arrays;

public class SplitMethod {
	public static void main(String[] args) {
		String s1 ="OG is a overhyped movie";
		String[] arr1 =s1.split(" ");
		System.out.println(Arrays.toString(arr1));
		
		String s2 ="Rishab Pant";
		String[] arr2 =s2.split("Rishab");
		System.out.println(Arrays.toString(arr2));
		
		String s3 ="Looase Mada";
		String[] arr3 =s3.split("");
		System.out.println(Arrays.toString(arr3));
		
		String s4 ="Yash";
		String[] arr4 =s4.split("as");
		System.out.println(Arrays.toString(arr4));
	}
}