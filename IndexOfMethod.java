package stringClassProgram;

public class IndexOfMethod {
	public static void main(String[] args) {
		String s = "Harshavardhan";

		System.out.println(s.indexOf('a'));
		System.out.println(s.indexOf('v'));
		System.out.println(s.indexOf("hav"));
		System.out.println(s.indexOf('a', 6));
		System.out.println(s.indexOf("ha", 7));
		System.out.println(s.indexOf('p'));
	}
}