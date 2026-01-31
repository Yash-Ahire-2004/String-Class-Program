package stringClassProgram;

public class CompareToMethod {
	public static void main(String[] args) {
		String s1 = "Qspider";
		String s2 = "Qspider";
		System.out.println(s1.compareTo(s2));

		String s3 = "Qspider";
		String s4 = "qspider";
		System.out.println(s3.compareTo(s4));

		String s5 = "Qspider";
		String s6 = "Pyspider";
		System.out.println(s5.compareTo(s6));
	}
}