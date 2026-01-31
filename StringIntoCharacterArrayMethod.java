package stringClassProgram;

public class StringIntoCharacterArrayMethod {
	public static void main(String[] args) {
		String s = "A B Devillers";
		System.out.println(s.length());
		
		char[] ch = s.toCharArray();
		System.out.println(ch.length);
		
		for (int i = 0; i < ch.length; i++) {
			System.out.println(ch[i]);
		}
	}
}