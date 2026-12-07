//Q63) WAP to take a sentence as user i/p. 
//concat the length of each word at the end and print it.
//I/p- "java c++ python"
//O/p- java4 c++3 python6

package stream_program;
import java.util.*;
import java.io.*;

public class Prog1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string : ");
		String s = sc.nextLine();
		ArrayList<String> al = new ArrayList<String>();
		for(String str : s.split(" ")) {
			al.add(str);
		}
		al.stream().map(x -> x+x.length()).forEach(x -> System.out.println(x));
	}

}
