//Q61) WAP to take n number of String as user input. Store the strings
//in Map dict DB based on first letter. Also all the word should be sorted.
//[interface - Dictionary , use anonymous inner class]
//Take a char as user i/p . find the associated word starting with that char.
//I/p- n = 4
//banana
//apple
//apricot
//avocado
//Char: a
//O/p- [apple, apricot, avocado]

package map;
import java.util.*;

interface Dictionary {
	void search(char c);
}

public class String_DB_Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TreeMap<Character, String> hm = new TreeMap<Character, String>();
		Dictionary d = new Dictionary() {
			public void search(char ch) {
				if(hm.containsKey(ch)) {
					System.out.println(hm.get(ch));
				} else {
					System.out.println("Not Present");
				}
			}
		};
		System.out.println("Enter words : ");
		String s[] = sc.nextLine().split(" ");
		for(String str : s) {
			char c = str.charAt(0);
			String res = str;
			if(hm.containsKey(c)) {
				res = hm.get(c)+" "+str;
			}
			hm.put(c, res);
		}
		System.out.println(hm);
		System.out.print("Search input : ");
		char ch = sc.nextLine().charAt(0);
		d.search(ch);
	}

}
