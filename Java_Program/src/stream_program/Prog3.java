//Q65) WAP program to take a list of strings as user i/p. 
//Replace the string with "digit:" for all strings, which are digits.
//I/p- java 27 python 35 473 c++
//O/p- java digit:27 python digit:35 digit:473 c++

package stream_program;

import java.util.*;
import java.io.*;

public class Prog3 {

	static boolean isDigit(String s) {
		for(char x : s.toCharArray()) {
			if(x > '9' || x < '0') {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string : ");
		String s = sc.nextLine();
		ArrayList<String> al = new ArrayList<String>();
		for(String str : s.split(" ")) {
			al.add(str);
		}
		al.stream().map(x -> {
			if(isDigit(x)) {
				return "digit:"+x;
			}
			return x;
		}).forEach(x -> System.out.println(x));
	}

}
