package stringClassProgram;

public class TrimMethod {
	public static void main(String[] args) {
		String s = "     Virat       is                        Playing";
		System.out.println(s.length());
		s = s.trim();
		System.out.println(s);
		System.out.println(s.length());
	}
}