package stringClassProgram;

public class ReplaceAllMethod {
	public static void main(String[] args) {
		String s = "   Aditya  Sir      come   everyday     to     announce     same     requirement ";
		s = s.trim().replaceAll("\\s+", " ");
		System.out.println(s);
	}
}