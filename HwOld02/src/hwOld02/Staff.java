package hwOld02;

public class Staff extends Employee {	
	public int getAnnualSalary() {
		return getSalary() * MONTHS_OF_YEAR;
	}
	
	@Override
	public void printEmployee() {
		System.out.printf("%-20s %3d %20s %15d %20d\n", 
				getName(), 
				getAge(), 
				getPosition(), 
				getSalary(), 
				getAnnualSalary());
	}
}
