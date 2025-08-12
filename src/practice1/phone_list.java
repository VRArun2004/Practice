package practice1;

import java.util.HashMap;
import java.util.Scanner;

public class phone_list {
	public static void main(String[] args) {
		HashMap<String, Long> p = new HashMap<>();
		p.put("arun", 8870187800l);
		p.put("chandru", 8489437891l);
		p.put("hitesh", 7464844785l);
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the contact");
		String n = s.nextLine();
		n = n.toLowerCase();
		s.close();
		long ph = num(p, n);
		if (ph > 0) {
			System.out.println("NAME    : " + n + "\nCONTACT : " + ph);
		} else
			System.out.println("! No such contact !");
	}

	public static long num(HashMap<String, Long> p, String n) {
		if (p.containsKey(n)) {
			return p.get(n);
		}
		return -1;
	}
}