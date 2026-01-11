import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


class ComparatorPopulation implements Comparator<Location> {
	@Override
	public int compare(Location l1, Location l2) {
		if (l1.getPopulation() < l2.getPopulation()) {
			return -1;
		} else if (l1.getPopulation() == l2.getPopulation()) {
			return 0;
		} else {
			return 1;
		}
	}
}

class ComparatorCityName implements Comparator<Location> {
	@Override
	public int compare(Location l1, Location l2) {
		if (l1.getCity().compareTo(l1.getCity()) < 0) {
			return -1;
		} else if (l1.getCity().compareTo(l1.getCity()) == 0) {
			return 0;
		} else {
			return 1;
		}
	}
}

class ComparatorCountryName implements Comparator<Location> {
	@Override
	public int compare(Location l1, Location l2) {
		if (l1.getCountry().compareTo(l1.getCountry()) < 0) {
			return -1;
		} else if (l1.getCountry().compareTo(l1.getCountry()) == 0) {
			if (l1.getCity().compareTo(l1.getCity()) < 0) {
				return -1;
			} else if (l1.getCity().compareTo(l1.getCity()) == 0) {
				return 0;
			} else {
				return 1;
			}
		} else {
			return 1;
		}
	}
}


public class LocationManagerApp {
	
	 public static final Comparator<Location> BY_POPULATION =
		        Comparator.comparing(Location::getPopulation);
	 

	
	public static void displayMenu() {
		System.out.println("----------------------------------------");
		System.out.println("1. 모든 도시의 전체 데이터 출력");
		System.out.println("2. 모든 도시의 인구수 출력");
		System.out.println("3. 모든 도시의 정보 삭제하기");
		System.out.println("4. 특정 도시의 위도, 경도 출력");
		System.out.println("5. 특정 도시의 인구 수 변경하기");
		System.out.println("6. 새로운 도시의 정보 입력하기");
		System.out.println("7. 특정 도시의 정보 삭제하기");
		System.out.println("8. 인구수 오름차순으로 출력하기");
		System.out.println("0. 프로그램 종료");
		System.out.println("----------------------------------------");
	}
	
	// option 1
	public static void displayAll(HashMap<String, Location> map, List<String> locationKey) {
		for (int i = 0; i < locationKey.size(); i++) {
			Location location = map.get(locationKey.get(i)); 
			if (location != null) {
				System.out.println(location);
			}
		}
	}
	
	// option 2
	public static void displayPopulation(HashMap<String, Location> map, List<String> locationKey) {
		for (int i = 0; i < locationKey.size(); i++) {
			Location location = map.get(locationKey.get(i));
			System.out.printf("%15s:%,20d\n", location.getCity(), location.getPopulation());
		}
	}
	
	// option 3
	public static void clearAll(HashMap<String, Location> map) {
		map.clear();
	}

	
	// option 4
	public static void displaySpecificCityLatiLongi(HashMap<String, Location> map, Scanner scanner) {
		String cityName;
		Location location;
		
		printCityNameText();
		cityName = scanner.nextLine();
		location = map.get(cityName);
		if (location == null) {
			System.out.printf("%s는 HashMap에 없습니다.\n", cityName);
		} else {
			System.out.printf("%s: 위도: %.2f, 경도: %.2f\n",
					cityName,
					location.getLatitude(), 
					location.getLongitude());
		}
	}
	
	// option 5
	public static void updateSpecificCityPopulation(HashMap<String, Location> map, Scanner scanner) {
		String cityName;
		Location location;
		long changedPopulation;
		
		printCityNameText();
		cityName = scanner.nextLine();
		location = map.get(cityName);
		
		if (location == null) {
			System.out.printf("%s는 HashMap에 없습니다.\n", cityName);
		} else {
			System.out.print("수정할 인구수 입력");
			changedPopulation = scanner.nextLong();
			scanner.nextLine();
			location.setPopulation(changedPopulation);
		}
	}
	
	// option 6
	public static void insertNewCity(HashMap<String, Location> map, 
									List<String> locationKey, 
									Scanner scanner) {
		
		String cityName;
		String countryName;
		double latitude;
		double longitude;
		long population;
		Location location;
		
		printCityNameText();
		cityName = scanner.nextLine();
		System.out.print("나라명 입력: ");
		countryName = scanner.nextLine();
		System.out.print("위도 입력: ");
		latitude = scanner.nextDouble();
		scanner.nextLine();
		System.out.print("경도 입력: ");
		longitude = scanner.nextDouble();
		scanner.nextLine();
		System.out.print("인구수 입력: ");
		population = scanner.nextLong();
		scanner.nextLine();
		
		location = new Location(cityName, longitude, latitude, countryName, population);
		
		map.put(cityName, location);
		locationKey.add(cityName);
		
		System.out.println(location + "생성 완료");
	}
	
	// option 7
	public static void deleteSpecificCity(HashMap<String, Location> map, 
										List<String> locationKey, 
										Scanner scanner) {
		
		String cityName;
			
		printCityNameText();
		cityName = scanner.nextLine();
		
		if (locationKey.remove(cityName)) {
			map.remove(cityName);
			System.out.println(cityName + "삭제 성공");
		} else {
			System.out.printf("%s가 HashMap에 존재하지 않습니다.\n", cityName);
		}
	}
	
	// option 8
	public static void displayPopAsc(HashMap<String, Location> map, List<String> locationKey) {
	
		List<Location> list = new ArrayList<Location>();
		Location location;
		
		for (int i = 0; i < map.size(); i++) {
			list.add(map.get(locationKey.get(i)));
		}
		
		Collections.sort(list, sortByPopulation);
		Collections.sort(list, BY_POPULATION);
		
		for (int i = 0; i < list.size(); i++) {
			location = list.get(i);
			System.out.printf("%15s:%,20d\n", location.getCity(), location.getPopulation());
		}
	}
	
	public static Comparator<Location> sortByPopulation = new Comparator<Location>() {
		@Override
		public int compare(Location l1, Location l2) {
			if (l1.getPopulation() < l2.getPopulation()) {
				return -1;
			} else if (l1.getPopulation() == l2.getPopulation()) {
				return 0;
			} else {
				return 1;
			}
		}
	};
	
	
	public static void printCityNameText() {
		System.out.print("도시명 입력: ");
	}
		


	public static void main(String[] args) {
		int option;
		
		List<String> locationKey = new ArrayList<String>();
		locationKey.add("Seoul");
		locationKey.add("Tokyo");
		locationKey.add("Beijing");
		locationKey.add("London");
		locationKey.add("Canberra");
		locationKey.add("Mexico City");
 		
		Location[] location = {
				new Location(locationKey.get(0), 37.56, 126.99, "South Korea", 23016000),
				new Location(locationKey.get(1), 35.68, 139.69, "Japan", 37732000),
				new Location(locationKey.get(2), 39.90, 116.40, "China", 18522000),
				new Location(locationKey.get(3), 51.50, -0.12, "United Kingdom", 11262000),
				new Location(locationKey.get(4), -35.29, 149.12, "Australia", 381488),
				new Location(locationKey.get(5), 19.43, -99.13, "Mexico", 21804000),
		};
		Scanner scanner = new Scanner(System.in);
				
		// 해시 맵 생성 및 삭제
		HashMap<String, Location> map = new HashMap<String, Location>();
		for (int i = 0; i < locationKey.size(); i++) {
			map.put(locationKey.get(i), location[i]);
		}
		
		while(true) {
			displayMenu();
			System.out.print("=> ");
			try {
				option = scanner.nextInt();
				scanner.nextLine();
				
				if (option == 0) break;
				
				switch(option) {
					case 1: 
						displayAll(map, locationKey);
						break;
					case 2:
						displayPopulation(map, locationKey);
						break;
					case 3:
						clearAll(map);
						break;
					case 4: 
						displaySpecificCityLatiLongi(map, scanner);
						break;
					case 5:
						updateSpecificCityPopulation(map, scanner);
						break;
					case 6:
						insertNewCity(map, locationKey, scanner);
						break;
					case 7:
						deleteSpecificCity(map, locationKey, scanner);
						break;
					case 8:
						displayPopAsc(map, locationKey);
						break;
					default: 
						System.out.println("Invalid Input bound: (0~8)");
					
				}
			} catch(InputMismatchException e) {
				System.out.println("Invalid Input value: (0~8)");
			}
		}
	}

}
