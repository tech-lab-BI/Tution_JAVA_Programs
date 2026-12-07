//Q69) WAP to take list of integer and find the max value 
//among all integer.
//I/p- [12, 45, 7, 89, 34]
//O/p- Max = 89

package stream_program;

import java.util.*;

public class List_Max {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string : ");
		String s = sc.nextLine();
		ArrayList<Integer> al = new ArrayList<Integer>();
		String srr[] = s.split(" ");
		for(String str : srr) {
			al.add(Integer.parseInt(str));
		}
		int m = al.stream().reduce(0, (a,b) -> (Math.max(a, b)));
		System.out.println("Max : "+m);
	}

}
