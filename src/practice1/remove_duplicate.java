package practice1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class remove_duplicate {
public static void main(String[] args) {
	ArrayList<String> s=new ArrayList<>();
	System.out.println("enter array size:");
	Scanner sc=new Scanner(System.in);
	int size=sc.nextInt();
	System.out.println("Enter the elements: ");
	while(size!=0) {
		s.add(sc.next());
		size--;
	}
	sc.close();
	System.out.println("Original List : "+s);
	System.out.println("unique List   : "+removeDuplicates(s));
}
public static List<String> removeDuplicates(ArrayList<String> s) {
	List<String> s1=s.stream().distinct().toList();
	return s1;
}
}
