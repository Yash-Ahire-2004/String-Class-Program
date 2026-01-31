package stringClassProgram;

public class ReplaceMethod {
	public static void main(String[] args) {
		String s = "Kolhi is calm Header";
		s = s.replace('H', 'L');
		System.out.println(s);
		s = s.replace("calm", "aggresive");
		System.out.println(s);
	}
}