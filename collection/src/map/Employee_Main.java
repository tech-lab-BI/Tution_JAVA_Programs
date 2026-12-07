//Q60) WAP to create a class Employee having instance variable 
//- id, name, salary, company, reference of Address class. 
//Create parameterized constructor and override toString().
//Create an Address class having instance variable - city, state, country, pin.
//Create parameterized constructor and also override toString().
//Create Main class and from main() take n number of Employee details as user input.
//(i) Store the emp data in Map database based on company.
//Now take an company name as user i/p. print all employee details work in the company.
//(ii) Again store all the data in Map database based on country.
//Now take country name as user i/p, print all employee details rotated in that country.
//NOTE: class EmpDet { ArrayList<Class> al; }

package map;
import java.util.*;
class Address{
	String city;
	String state;
	String country;
	String pin;
	public Address(String city, String state, String country, String pin) {
		this.city = city;
		this.state = state;
		this.country = country;
		this.pin = pin;
	}
	public String toString() {
		System.out.println("City : "+city);
		System.out.println("state : "+state);
		System.out.println("country : "+country);
		System.out.println("pin : "+pin);
		return null;
	}
}
class Employee{
	String name;
	int salary;
	String company;
	Address add;
	public Employee(String name, int salary, String company, Address add) {
		this.name = name;
		this.salary = salary;
		this.company = company;
		this.add = add;
	}
	public String toString() {
		System.out.println("name : "+name);
		System.out.println("salary : "+salary);
		System.out.println("company : "+company);
		System.out.println("add : "+add);
		return null;
	}
}
class EmployeeDetails{
	ArrayList<Employee> al;
}
public class Employee_Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Employee> al = new ArrayList<Employee>();
		String city;
		String state;
		String country;
		String pin;
		String name;
		int salary;
		String company;
		System.out.print("Number employee : ");
		int n = sc.nextInt();
		while(n>0) {
			System.out.print("Name : ");
			name = sc.nextLine();
			System.out.print("salary : ");
			salary = sc.nextInt();
			System.out.print("company : ");
			company = sc.nextLine();
			System.out.print("city : ");
			city = sc.nextLine();
			System.out.print("state : ");
			state = sc.nextLine();
			System.out.print("country : ");
			country = sc.nextLine();
			System.out.print("pin : ");
			pin = sc.nextLine();
			Address add = new Address(city, state, country, pin);
			Employee emp = new Employee(name, salary, company, add);
			n--;
		}
	}

}
