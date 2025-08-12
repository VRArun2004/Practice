package practice1;

import java.util.ArrayList;
import java.util.Scanner;

public class first_last_index {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter size");
	Integer size=s.nextInt();
	ArrayList<Integer> a=new ArrayList<>();
	System.out.println("enter elements of a");
	for(int i =0;i<size;i++) {
		a.add(s.nextInt());
	}
	System.out.println("enter target");
	int t=s.nextInt();
	a.sort((c,d)->c-d);
	System.out.println("sorted array");
	System.out.println(a);
	ArrayList<Integer> tar=new ArrayList<>();
    tar.add(a.indexOf(t));
    tar.add(a.lastIndexOf(t));
    System.out.println(tar);
}
}
