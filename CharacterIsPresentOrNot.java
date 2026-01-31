package stringClassProgram;

import java.util.Scanner;

public class CharacterIsPresentOrNot {
	public static void main(String[] args) {
		String s = "Aamayaka";
		System.out.println("Enter the Character to check it is present in " + s + " or not");
		Scanner sc = new Scanner(System.in);
		char c = sc.next().charAt(0);

		if (s.indexOf(c) == -1) {
			System.out.println("The given character " + c + " is not present");
		} else {
			System.out.println("The given character " + c + " is present");
		}
	}
}