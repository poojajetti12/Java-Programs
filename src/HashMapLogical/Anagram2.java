package HashMapLogical;

public class Anagram2 {
	public static void main(String[] args) {
		String s1="abc";
		String s2="cba";
		int arr[]=new int[256];
		if(s1.length()!=s2.length()) {
			System.out.println("not anagram");
			return;
		}
		for(int i=0;i<s1.length();i++) {
			arr[s1.charAt(i)]++;
			arr[s2.charAt(i)]--;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
			System.out.println("not anagram");
			return;
		}
		}
		System.out.println("anagram");
	}
}

