package practice1;

import java.util.HashMap;
import java.util.Scanner;

public class string_a_z_add {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the string");
		String st = s.nextLine();
		st = st.toLowerCase();
		System.out.println("enter repeatation");
		int k = s.nextInt();
		HashMap<Character, Integer> map = new HashMap<>();
		char ch = 'a';
		for (int i = 1; i <= 26; i++) {
			map.put(ch, i);
			ch += 1;
		}
		String sum = "";
		for (char cc : st.toCharArray()) {
			sum += map.get(cc);
		}
		System.out.println(sum);
		
		  while (k > 0) {
	            int digitsum = 0;
	            int i = 0;
	            while (i < sum.length()) {
	                digitsum += sum.charAt(i)-'0';
	                i++;
	            }
	            sum = "" + digitsum;
	            k--;
	        }
		System.out.println(sum);
	}
}
