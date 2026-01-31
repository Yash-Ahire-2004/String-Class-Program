package stringClassProgram;

import java.util.Scanner;

public class UpperCamelCaseSentenceProgram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Sentence: ");
		String input = sc.nextLine();
		String output = "";
		String[] arr = input.split(" ");

		for (int i = 0; i < arr.length; i++) {
			String s = arr[i];
			String temp = s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
			output = output + temp + " ";
		}
		output = output.trim();
		System.out.println(output);
	}
}