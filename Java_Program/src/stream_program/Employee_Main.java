//Q66) Create a class named Employee having instance variables 
//- name, salary, company. create a method show(), which will print 
//the details of employee. also create parameterized constructor.
//Create Main class and from main(), take n number of employee details 
//as user input and print the details as below using stream class.
//(i) print the details of employee having salary greater than 1000/-
//(ii) print the details of employee, who are working in "TCS"
//(iii) print the details of employee, who are having middle name.
//I/p- n = 3
//Rahul Kumar Sharma 25000 TCS
//Anita Verma 900 Infosys
//Suresh Das 15000 TCS
//O/p- (i) Salary > 1000:
//Rahul Kumar Sharma 25000 TCS
//Suresh Das 15000 TCS
//(ii) Company TCS:
//Rahul Kumar Sharma 25000 TCS
//Suresh Das 15000 TCS
//(iii) Middle name:
//Rahul Kumar Sharma 25000 TCS

package stream_program;
import java.util.*;

class Employee{
	String name;
	int salary;
	String company;
	Address add;
	public Employee(String name, int salary, String company, String city, String state, String country, String pin) {
		super();
		this.name = name;
		this.salary = salary;
		this.company = company;
		this.add = new Address(city, state, country, pin);
	}
	void display() {
		System.out.println("Name : "+name);
		System.out.println("Salary : "+salary);
		System.out.println("Company : "+company);
		add.display();
	}
}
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
	void display() {
		System.out.println("City : "+city);
		System.out.println("State : "+state);
		System.out.println("Country : "+country);
		System.out.println("Pin : "+pin);
	}
}
public class Employee_Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Number of Emp : ");
		int n = sc.nextInt();sc.nextLine();
		String name;
		int salary;
		String company;
		String city;
		String state;
		String country;
		String pin;
		System.out.println("Enter details ---------  ");
		ArrayList<Employee> e = new ArrayList<Employee>();
		for(int i=0;i<n;i++) {
			System.out.print("Name : ");
			name = sc.nextLine();
			System.out.print("salary : ");
			salary = sc.nextInt();sc.nextLine();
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
			e.add(new Employee(name,salary,company,city,state,country,pin));
			System.out.println("-------------------------");
		}
		System.out.println("Emp det with salary >= 1000 : ");
		e.stream().filter(emp -> emp.salary >= 1000).forEach(emp -> emp.display());
		System.out.println("Emp det with company = TCS : ");
		e.stream().filter(emp -> emp.company.equalsIgnoreCase("TCS")).forEach(emp -> emp.display());
		
		e.stream().filter(emp -> emp.name.contains(" "))
			.filter(emp -> emp.name.split(" ").length == 3)
			.forEach(emp -> emp.display());
	}

}
