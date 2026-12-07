//Q64) WAP to take an array of int as user i/p apply (2* number) for 
//all prime numbers and print it in sorted order.
//I/p- [5, 4, 2, 9, 3]
//O/p- [4, 6, 10]

package stream_program;

import java.util.*;
import java.io.*;

public class Prog2 {

	static boolean isPrime(int n) {
		for(int i=2;i<=n/2;i++) {
			if(n%2==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string : ");
		String s = sc.nextLine();
		ArrayList<Integer> al = new ArrayList<Integer>();
		for(String str : s.split(" ")) {
			al.add(Integer.parseInt(str));
		}
		al.stream().filter(x -> isPrime(x)==true ).map(x -> x*2).sorted().forEach(x -> System.out.println(x));
	}

}
