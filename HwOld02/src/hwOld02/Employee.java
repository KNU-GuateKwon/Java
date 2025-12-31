package hwOld02;

public class Employee {
	public int MONTHS_OF_YEAR = 12;
	private int age;
	private int salary;
	private String position;
	private String fullName;
	
	public Employee() {}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public void setPosition(String position) {
		this.position = position;
	}
	
	public void setName(String firstName, String lastName) {
		this.fullName = firstName + " " + lastName;
	}
	
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	public void printEmployee() {
		System.out.printf("%-20s %3d %20s %15d\n", getName(), getAge(), getPosition(), getSalary());
	}
	
	public String getName() {
		return fullName;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getPosition() {
		return position;
	}
	
	public int getSalary() {
		return salary;
	}
}
