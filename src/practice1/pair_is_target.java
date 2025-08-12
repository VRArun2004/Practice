package practice1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class pair_is_target {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter size");
	Integer size=s.nextInt();
	ArrayList<Integer> a=new ArrayList<>();
	System.out.println("enter elements");
	for(int i =0;i<size;i++) {
		a.add(s.nextInt());
	}
	a.sort((c,b)->b-c);
	System.out.println("enter target");
	int k=s.nextInt();
	name(a, k);
	s.close();
}
public static void name(ArrayList<Integer> a,int key) {
	int count =0;
	HashSet<Integer> ss=new HashSet<>();
	for(int i=0;i<a.size();i++) {
		for(int j=i+1;j<a.size();j++) {
			if(a.get(i)-a.get(j)==key&&!ss.contains(a.get(j))) {
				ss.add(a.get(i));
				ss.add(a.get(j));
				count++;
			}
		}
	}
	System.out.println("count : "+count);
}
}
