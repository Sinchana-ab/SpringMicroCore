package strings;

public class Strings_immutable {
	public static void main(String[] args) {
		String s = "hello";
		s.concat(" world");
		System.out.println(s);
		s = s.concat(" world");
		System.out.println(s);
		s = "hello world";
		System.out.println(s);
	}
}
