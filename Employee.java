package employee;

public class Employee {
	String name;
	String id;
	double salary;
	Employee(String name,String id,double salary){
	this.name=name;
	this.id=id;
	this.salary=salary;
	}
	void display_details() {
	System.out.println("Employee name:"+this.name);
	System.out.println("Employee id:"+this.id);
	System.out.println("Employee salary:"+this.salary);
	}
	void increased_salary(double percentage) {
	double increment =(percentage*this.salary)/100;
	this.salary=increment+this.salary;
	System.out.println("increment salary of the employee is "+this.salary);
	}

}
