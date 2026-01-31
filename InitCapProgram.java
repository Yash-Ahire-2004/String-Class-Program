package stringClassProgram;

import java.util.Scanner;

public class InitCapProgram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Word: ");
		String input = sc.next();

		String output = input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
		System.out.println(output);
	}
}