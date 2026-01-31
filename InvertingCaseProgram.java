package stringClassProgram;

import java.util.Scanner;

public class InvertingCaseProgram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String value");
		String input = sc.nextLine();
		String output = "";

		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);

			if (c >= 'A' && c <= 'Z') {
				output = output + (c + "").toLowerCase();
			} else {
				output = output + (c + "").toUpperCase();
			}
		}
		System.out.println(output);
	}
}