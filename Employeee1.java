package employee;

public class Employeee1 {

	public static void main(String[] args) {
		Employee e1=new Employee("anushka","nnm24is084",70000);
		Employee e2=new Employee("felicia","nnm24is083",80000);
		e1.display_details();
		e2.display_details();
		e1.increased_salary(2);
		e2.increased_salary(3);
		e1.display_details();
		e2.display_details();
		}
		

		
	}

