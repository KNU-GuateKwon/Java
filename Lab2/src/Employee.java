//2021115744 권구태 
public class Employee {
	private String firstName;
	private String lastName;
	private String fullName;
	private String position;
	private int age;
	private int salary;
	
	
	public Employee() {};
	
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public void setName(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}
	
	public void setPosition(String position) {
		this.position = position;
	}
	
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	public void printEmployee() {
		System.out.printf("%-20s %3d %20s %,15d\n", getName(), getAge(), getPosition(), getSalary());
	}
	
	public String toString() {
		return String.format("%-20s %3d %20s %,15d\n", getName(), getAge(), getPosition(), getSalary());
	}

	public int getAge() {
		return age;
	}
	
	public String getName() {
		fullName = firstName + " " + lastName;
		return fullName;
	}
	
	public int getSalary() {
		return salary;
	}
	
	public String getPosition() {
		return position;
	}
}
