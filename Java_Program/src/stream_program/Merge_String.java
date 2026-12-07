//Q68) WAP to take a list of Strings. merge all the strings 
//to a single string and print the result.
//I/p- ["java", "stream", "api"]
//O/p- javastreamapi

package stream_program;
import java.util.*;

public class Merge_String {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<String> al = new ArrayList<String>();
		System.out.print("Number of String : ");
		int n  = sc.nextInt();sc.nextLine();
		for(int i=0;i<n;i++) {
			String s = sc.nextLine();
			al.add(s);
		}
		String s = al.stream().reduce("", (a,b) -> (a.concat(b)));
		System.out.println(s);
	}

}
