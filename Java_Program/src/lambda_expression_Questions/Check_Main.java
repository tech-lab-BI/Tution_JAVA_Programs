//Q62) WAP to create an interface Check having abstract methods -
//- void evenOdd (int x)
//- void prime (int x)
//- int sum (ArrayList<Integer> al)
//Create Main class and from main(), implement the above abstract
//methods using anonymous inner class and call those methods.
//I/p- x = 7
//List: [1, 2, 3, 4, 5]
//O/p- Odd
//Not prime
//Sum = 15

package lambda_expression_Questions;
import java.util.*;

interface Check{
	void evenOdd(int x);
	void prime(int x);
	int sum(ArrayList<Integer> al);
}
public class Check_Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> al = new ArrayList<Integer>();
		int x;
		Check c = new Check() {
			public void evenOdd(int x) {
				if(x/2*2 == x)
					System.out.println(x+" is even");
				else
					System.out.println(x+" is odd");
			}
			public void prime(int x) {
				for(int i = 2;i<x/2;i++){
					if(x%i==0) {
						System.out.println(x+" is not prime.");
						return;
					}
				}
				System.out.println(x+" is prime");
			}
			public int sum(ArrayList<Integer> al) {
				int s = 0;
				for(int x : al) {
					s+=x;
				}
				return s;
			}
		};
		System.out.print("Check Even or Odd : ");
		x = sc.nextInt();
		c.evenOdd(x);
		System.out.print("Check Prime : ");
		x = sc.nextInt();sc.nextLine();
		c.prime(x);
		System.out.print("Enter array : ");
		String s[] = sc.nextLine().split(" ");
		for(String str : s) {
			al.add(Integer.parseInt(str));
		}
		System.out.println("Sum of Array : "+c.sum(al));
	}

}
