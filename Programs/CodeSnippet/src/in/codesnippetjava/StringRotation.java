package in.codesnippetjava;

public class StringRotation {

	public static void main(String[] args) {
		System.out.println(areRotations("abcd", "cdab"));
		System.out.println(areRotations("abcd", "acbd"));
	}	
		public static boolean areRotations(String s1, String s2) {
			if(s1.length() != s2.length())
			return false;
			
			// concatenate s1 with itself
			String doubled = s1 + s1;
			// abcdabcd
			// check if s2 is substring
			return doubled.contains(s2);
		}

}
