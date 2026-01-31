package stringClassProgram;

public class PrimitiveValuesToStringMethod {
	public static void main(String[] args) {
		int a = 10;
		String s1 = String.valueOf(a);
		System.out.println(s1);

		boolean b = true;
		String s2 = String.valueOf(b);
		System.out.println(s2);

		char c = 'Y';
		String s3 = String.valueOf(c);
		System.out.println(s3);

		double d = 79.00;
		String s4 = String.valueOf(d);
		System.out.println(s4);
	}
}