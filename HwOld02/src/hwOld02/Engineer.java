package hwOld02;

public class Engineer extends Employee {
	private static final int OVER_PAY_PER_DAY = 3;
	private int overworkingDay;
	
	@Override
	public void printEmployee() {
		System.out.printf("%-20s %3d %20s %20d %15d %20d\n", 
				getName(), 
				getAge(), 
				getPosition(), 
				getOverworkingPay(), 
				getSalary(),
				getAnnualSalary());
	}
	
	public void setOverworkingDay(int overworkingDay) {
		this.overworkingDay = overworkingDay;
	}
	
	public int getOverworkingPay() {
		return overworkingDay * OVER_PAY_PER_DAY;
	}
	
	public int getAnnualSalary() {
		return (getSalary() + getOverworkingPay()) * MONTHS_OF_YEAR;
	}
}
