package stringClassProgram;

public class ReverseOrderOfWords {
	public static void main(String[] args) {
		String s = "Yash used to attend all classes";
		String[] arr = s.split(" ");
		String output = "";

		for (int i = arr.length - 1; i >= 0; i--) {
			output = output + arr[i] + " ";
		}
		output = output.trim();
		System.out.println(output);
	}
}