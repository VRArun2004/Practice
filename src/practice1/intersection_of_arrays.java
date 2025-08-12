package practice1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class intersection_of_arrays {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter size1");
	Integer size=s.nextInt();
	ArrayList<Integer> a=new ArrayList<>();
	System.out.println("enter elements of a");
	for(int i =0;i<size;i++) {
		a.add(s.nextInt());
	}
	System.out.println("enter size2");
	int size1=s.nextInt();
	ArrayList<Integer> a1=new ArrayList<>();
	System.out.println("enter elements of a1");
	for(int i =0;i<size1;i++) {
		a1.add(s.nextInt());
	}
	name(a, a1);
}
public static  void name(ArrayList<Integer> a,ArrayList<Integer> a1) {
	List<Integer> h=new ArrayList<>(a);
	h.retainAll(a1);
	System.out.println(h);
}
}
