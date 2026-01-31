package stringClassProgram;

public class CharacterArrayIntoStringMethod {
	public static void main(String[] args) {
		
		char[] c1 = {'Y','A','S','H'};
		String s1 = new String(c1);
		System.out.println(s1);
	
		char[] c2 = {'A','H','I','R','E'};
		String s2 = String.valueOf(c2);
		System.out.println(s2);
	}
}