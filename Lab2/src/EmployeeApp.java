//2021115744 권구태 
import java.util.Scanner;

public class EmployeeApp {
	private static final int MAX_NUM = 5;
	
	private static void printTitle(String title1, String title2) {
		System.out.println("----------------------------------------");
		System.out.printf("%-20s: %-20s\n", title1, title2);
		System.out.println("----------------------------------------");
	}
	
	private static void printTitle(String title1, String title2, String title3, String title4) {
		System.out.println("---------------------------------------------------------------");
		System.out.printf("%-20s %3s %20s %15s\n", title1, title2, title3, title4);
		System.out.println("---------------------------------------------------------------");
	}
	
	private static void displayAllPosition(Employee[] employees) {
		
		printTitle("Name", "Position");
		
		for (Employee employee : employees) {
			System.out.printf("%-20s: %-20s\n", employee.getName(), employee.getPosition());
		}
	}
	
	private static void displayAllSalary(Employee[] employees) {
		
		printTitle("Name", "Salary");
		
		for (Employee employee : employees) {
			System.out.printf("%-20s: %,-15d\n", employee.getName(), employee.getSalary());
		}
	}
	
	private static void displayAllInformation(Employee[] employees) {
		
		printTitle("Name", "Age", "Position", "Salary");
		
		for (Employee employee : employees) {
			employee.printEmployee();
		}
		
		System.out.println();
		
		for (Employee employee : employees) {
			System.out.print(employee.toString());
			
		}
	}
	
	
	public static void main(String[] args) {
		int menu;
		
		Scanner scanner = new Scanner(System.in);
		Employee[] employees = new Employee[5];
		
		for (int i = 0; i < MAX_NUM; i++) {
			employees[i] = new Employee();
		}
		
		employees[0].setName("Alan", "Cooper");
		employees[0].setPosition("Senior Engineer");
		employees[0].setAge(34);
		employees[0].setSalary(6500000);
		
		employees[1].setName("Brendan", "Eich");
		employees[1].setPosition("Junior Engineer");
		employees[1].setAge(26);
		employees[1].setSalary(5000000);

		employees[2].setName("Dennis", "Richie");
		employees[2].setPosition("Chief Engineer");
		employees[2].setAge(38);
		employees[2].setSalary(7800000);

		employees[3].setName("Larry", "Wall");
		employees[3].setPosition("Team Leader");
		employees[3].setAge(42);
		employees[3].setSalary(8200000);
		
		employees[4].setName("Richard", "Stallman");
		employees[4].setPosition("Project Manager");
		employees[4].setAge(46);
		employees[4].setSalary(9000000);
		
		
		while(true) {
			System.out.println("=====================================");
			System.out.println("1. Display all positions");
			System.out.println("2. Display all salaries");
			System.out.println("3. Display all information");
			System.out.println("0. Quit");
			System.out.println("=====================================");
			System.out.print("-> ");

			menu = scanner.nextInt();
			scanner.nextLine();
			
			if (menu == 1)
				displayAllPosition(employees);
			else if (menu == 2)
				displayAllSalary(employees);
			else if (menu == 3)
				displayAllInformation(employees);
			else if (menu == 0) {
				System.out.println("Bye!");
				break;
			}
			else {
				System.out.println("Wrong number. Type again!");
			}
		}
		
		scanner.close();
	}

}
