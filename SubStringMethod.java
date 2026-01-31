package stringClassProgram;

public class SubStringMethod {
	public static void main(String[] args) {
		String s1 = "King Kolhi";
		String s2 = "Rohit Sharma";
		String s3 = "M S Dhoni";
		String s4 = "Hardik Pandya";

		System.out.println(s1.substring(5));
		System.out.println(s2.substring(2, 5));
		System.out.println(s3.substring(0, 5));
		System.out.println(s4.substring(0, 4));
		System.out.println(s4.substring(0, 4) + " " + s2.substring(2, 5) + s2.substring(4, 5) + s1.substring(1, 4)
				+ s4.substring(6));
	}
}