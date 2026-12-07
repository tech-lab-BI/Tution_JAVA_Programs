//Q67) WAP to take a list of Integers. count all the prime number
//from the list and find their sum. also store the prime number in
//separate list and print it.
//I/p- [2, 4, 5, 6, 7, 10]
//O/p- Count = 3
//Sum = 14
//Prime list = [2, 5, 7]

package stream_program;
import java.util.*;

public class Count_Prime {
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
		System.out.println("Enter list : ");
		String s = sc.nextLine();
		ArrayList<Integer> al = new ArrayList<Integer>();
		ArrayList<Integer> pl = new ArrayList<Integer>();
		for(String str : s.split(" ")) {
			al.add(Integer.parseInt(str));
		}
		int r = al.stream().filter(x -> isPrime(x)==true ).peek(x -> pl.add(x)).reduce(0, (a,b) -> (a+b));
		System.out.println("Sum : "+r);
		System.out.println(pl);
	}
}
