package hwOld02;

import java.util.Scanner;

public class EmployeeApp {
	private static final int NUM_OF_EMP = 3;
	
	private static void setData(Employee[] employees) {
	
		if (employees instanceof Staff[] staff) {
			// Staff #1
			staff[0].setName("John", "Smith");
			staff[0].setAge(25);
			staff[0].setPosition("Nercomer");
			staff[0].setSalary(300);

			// Staff #2
			staff[1].setName("Marry", "Anne");
			staff[1].setAge(45);
			staff[1].setPosition("Executive");
			staff[1].setSalary(600);
			
			// Staff #3
			staff[2].setName("Sue", "Jones");
			staff[2].setAge(38);
			staff[2].setPosition("Office manager");
			staff[2].setSalary(450);
		} 
		else if (employees instanceof Engineer[] engineer) {
			// Engineer #1
			engineer[0].setName("Bob", "Lewis");	
			engineer[0].setAge(28);
			engineer[0].setPosition("Junior Engineer");
			engineer[0].setSalary(350);
			engineer[0].setOverworkingDay(17);
			
			// Engineer #2
			engineer[1].setName("Lisa", "Barnes");	
			engineer[1].setAge(37);
			engineer[1].setPosition("Senior Engineer");
			engineer[1].setSalary(580);
			engineer[1].setOverworkingDay(20);
			
			// Engineer #3
			engineer[2].setName("Michael", "Kevin");	
			engineer[2].setAge(46);
			engineer[2].setPosition("SW Manager");
			engineer[2].setSalary(650);
			engineer[2].setOverworkingDay(20);
		}
	}
	
	// Staff 출력 헤드 
	private static void printHead(
			String name, 
			String age, 
			String position, 
			String salary, 
			String annualSalary
			) {
		System.out.println("[Staff]");
		System.out.printf("%-20s %3s %20s %15s %20s\n", name, age, position, salary, annualSalary);
		System.out.println("------------------------------------------------------------------------------------------");
	}
	
	// Engineer 출력 헤드
	private static void printHead(
			String name, 
			String age, 
			String position,
			String overworkingPay,
			String salary, 
			String annualSalary
			) {
		System.out.println("[Engineer]");
		System.out.printf("%-20s %3s %20s %20s %15s %20s\n", name, age, position, overworkingPay, salary, annualSalary);
		System.out.println("---------------------------------------------------------------------------------------------------------");
	}
	
	private static void printHead(String title, String name, String salary, String yearlySalary) {
		System.out.println("[" + title + "]");
		System.out.printf("%-20s %15s %20s\n", name, salary, yearlySalary);
		System.out.println("----------------------------------------------------------");
	}
	
	private static void printHead(String title, String name, String position) {
		System.out.println("[" + title + "]");
		System.out.printf("%-20s %20s\n", name, position);
		System.out.println("--------------------------------------------");
	}
 	
	// 직원 전체 정보 출력
	private static void displayAllEmployeesInformation(Staff[] staffs, Engineer[] engineers) {
		displayAllStaffsInformation(staffs);
		displayAllEngineersInformation(engineers);
	}
	
	// staff 정보 출력
	private static void displayAllStaffsInformation(Staff[] staffs) {
		printHead("Name", "Age", "Position", "Salary", "Annual Salary");
		for (Staff staff : staffs) {
			staff.printEmployee();
		}
		System.out.println();
	}
	
	// engineer 정보 출력
	private static void displayAllEngineersInformation(Engineer[] engineers) {
		printHead("Name", "Age", "Position", "Overworking Pay", "Salary", "Annual Salary");
		for (Engineer engineer : engineers) {
			engineer.printEmployee();
		}
		System.out.println();
	}
	
	private static void displayAllEmployeesNameSalaryAnnualSalary(Employee[][] twoDimensionEmployees) {
		for (Employee[] employees : twoDimensionEmployees) {
			if (employees instanceof Staff[] staffs) {
				printHead("Staff", "Name", "Salary", "Yearly Salary");
				for (Staff staff : staffs) {
					System.out.printf("%-20s %15d %20d\n", staff.getName(), staff.getSalary(), staff.getAnnualSalary());
				}
				System.out.println();
			}
			if (employees instanceof Engineer[] engineers) {
				printHead("Engineer", "Name", "Salary", "Yearly Salary");
				for (Engineer engineer : engineers) {
					System.out.printf("%-20s %15d %20d\n", engineer.getName(), engineer.getSalary(), engineer.getAnnualSalary());
				}
				System.out.println();
			}
		}
	}
	
	private static void displayAllEmployeesNamePosition(Employee[][] twoDimensionEmployees) {
		for (Employee[] employees : twoDimensionEmployees) {
			if (employees instanceof Staff[] staffs) {
				printHead("Staff", "Name", "Position");
				for (Staff staff : staffs) {
					System.out.printf("%-20s %20s\n", staff.getName(), staff.getPosition());
				}
				System.out.println();
			}
			if (employees instanceof Engineer[] engineers) {
				printHead("Engineer", "Name", "Position");
				for (Engineer engineer : engineers) {
					System.out.printf("%-20s %20s\n", engineer.getName(), engineer.getPosition());
				}
				System.out.println();
			}
		}
	}

	public static void main(String[] args) {
		int option;
		
		Scanner scanner = new Scanner(System.in);
		Staff[] staffs = new Staff[NUM_OF_EMP];
		Engineer[] engineers = new Engineer[NUM_OF_EMP];
		Employee[][] twoDimensionEmployees = {staffs, engineers};

		
		for (int i = 0; i < NUM_OF_EMP; i++) {
			staffs[i] = new Staff();
			engineers[i] = new Engineer();
		}
		
		setData(staffs);
		setData(engineers);


		while(true) {
			System.out.println("========================================================");
			System.out.println("1. Display all employees' information (Staff, Engineer)");
			System.out.println("2. Display all staffs' information");
			System.out.println("3. Display all engineers' information");
			System.out.println("4. Display all employees' name, salary, annual salary");
			System.out.println("5. Display all employees' name, position");
			System.out.println("0. Quit");
			System.out.println("========================================================");
			System.out.print("-> ");
			
			option = scanner.nextInt();
			scanner.nextLine();
			
			if (option == 0) {
				System.out.println("Bye!");
				break;
			}
			
			switch(option) {
				case 1:
					displayAllEmployeesInformation(staffs, engineers);
					break;
				case 2:
					displayAllStaffsInformation(staffs);
					break;
				case 3:
					displayAllEngineersInformation(engineers);
					break;
				case 4:
					displayAllEmployeesNameSalaryAnnualSalary(twoDimensionEmployees);
					break;
				case 5:
					displayAllEmployeesNamePosition(twoDimensionEmployees);
			}
		}
		
		scanner.close();
	}

}
