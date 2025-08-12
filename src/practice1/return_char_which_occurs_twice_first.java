package practice1;

import java.util.Scanner;
import java.util.Stack;

public class return_char_which_occurs_twice_first {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the string");
		String st = s.nextLine();
		st = st.toLowerCase();
		Stack<Character> c = new Stack<>();
		for (char ch : st.toCharArray()) {
			if (!c.contains(ch)) {
				c.push(ch);
			} else {
				System.out.println(ch);
				break;
			}
		}
		s.close();
	}
}
