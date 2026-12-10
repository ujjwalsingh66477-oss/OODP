class person{
	void displayInfo() {
		System.out.println("This is a person");
		
	}
}
class Employee extends person{
	void displayRole() {
		System.out.println("Role:Employee");
	}
}
class Manager extends Employee{
	void displayDepartment() {
		System.out.println("Departmanet:Manager");
	}
}
public class q2 {
	public static void main(String[] args) {
		
		Manager m= new Manager();
		
		m.displayInfo();
		m.displayRole();
		m.displayDepartment();
		
		
		
	}

}
