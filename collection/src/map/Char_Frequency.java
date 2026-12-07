//Q59(i)) WAP to count the character in a given string, where string will be taken as user i/p.
//I/p- success
//O/p- s = 3
//c = 2
//u = 1
//e = 1
//
//Q59(ii)) WAP to find the 2nd most frequent char in a given string.
//I/p- (same as above: success)
//O/p- 'c'
//
//Q59(iii)) WAP to find all non repetitive char in a given string.
//I/p- (same as above: success)
//O/p- 'u', 'e'

package map;
import java.util.*;
public class Char_Frequency {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean flag=false;
		char key,maxKey;
		String secondHighest = "NA";
		int val,maxVal=0;
		System.out.print("Enter string : ");
		String s = sc.nextLine();
		HashMap<Character, Integer> hm = new HashMap<Character, Integer>();
		for(int i=0;i<s.length();i++) {
			key = s.charAt(i);
			if(!hm.containsKey(key)) {
				val = 1;
			} else {
				val = hm.get(key)+1;
			}
			hm.put(key, val);
		}
		System.out.println(hm);
		
		incomplete
//		for(Map.Entry<Character, Integer> tem : hm.entrySet()) {
//			if(maxVal < tem.getValue()) {
//				secondHighest = maxVal+"";
//				maxKey = tem.getKey();
//				maxVal = tem.getValue();
//				
//			}
//		}
//		System.out.println("2nd highest : "+secondHighest);
		
		flag = false;
		System.out.print("Unique key : ");
		for(Map.Entry<Character, Integer> tem : hm.entrySet()) {
			if(tem.getValue() == 1) {
				System.out.print(tem.getKey()+" ");
				if(!flag) 
					flag=true;
			}
		}
		if(!flag)
			System.out.println("No unique key.");
	}

}
