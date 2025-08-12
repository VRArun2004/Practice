package practice1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Anagram {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter the size of the array: ");
		int size = scan.nextInt();
		scan.nextLine();
		ArrayList<String> arr = new ArrayList<>();
		System.out.print("Enter the elements: ");
		for (int i = 0; i < size; i++) {
			arr.add(scan.nextLine());
		}
		HashMap<Integer, ArrayList<String>> map = new HashMap<>();

		for (String word : arr) {
			int key = ascii(word);
			map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
		}

		// Collect only groups that have more than one anagram
		ArrayList<ArrayList<String>> result = new ArrayList<>();
		for (ArrayList<String> group : map.values()) {
			if (group.size() > 1) {
				result.add(group);
			}
		}

		System.out.println(result);
	}

	public static int ascii(String s) {
		s = s.toLowerCase();
		int asci = 0;
		for (char ch : s.toCharArray()) {
			asci += ch;
		}
		return asci;
	}
}
