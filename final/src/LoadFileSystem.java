// 2021115744 권구태

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class LoadFileSystem {
	private String filename = "language.txt";
	private String line;
	HashMap<String, Language> map = new HashMap<String, Language>();
	List<Language> keyList = new ArrayList<Language>();
	BufferedReader br;
	Language language;

	
	public LoadFileSystem() {
		readFile();
	}
	
	
	public static Comparator<Language> sortByName = new Comparator<Language>() {
		@Override
		public int compare(Language l1, Language l2) {
			if (l1.getName().compareTo(l2.getName()) < 0) {
				return -1;
			} else if (l1.getName().compareTo(l2.getName()) == 0) {
				return 0;
			} else {
				return 1;
			}
		}
	};
	
	public static Comparator<Language> sortByChange = new Comparator<Language>() {
		@Override
		public int compare(Language l1, Language l2) {
			if (l1.getChange() > l2.getChange()) {
				return -1;
			} else if (l1.getChange() == l2.getChange()) {
				return 0;
			} else {
				return 1;
			}
		}
	};
	
	public static Comparator<Language> sortByShare = new Comparator<Language>() {
		@Override
		public int compare(Language l1, Language l2) {
			if (l1.getShare() > l2.getShare()) {
				return -1;
			} else if (l1.getShare() == l2.getShare()) {
				return 0;
			} else {
				return 1;
			}
		}
	};
	
	
	public void readFile() {
		try {
			br = new BufferedReader(new FileReader(filename));
			while((line = br.readLine()) != null) {
				String[] tokens = line.split(",");
				language = new Language(tokens[0], Double.parseDouble(tokens[1]), Double.parseDouble(tokens[2]));
				keyList.add(language);
				map.put(tokens[0], language);
			}
			br.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace(); 
		}catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void displayAllData() {
		System.out.println("-------------------------------------");
		System.out.printf("%5s%13s%9s%9s\n", "Index", "Name", "Share", "Change");
		System.out.println("-------------------------------------");
		for (int i = 0; i < map.size(); i++) {
			String key = keyList.get(i).getName();
			System.out.printf("[%d]", i + 1);
			System.out.println(map.get(key));
		}
	}
	
	public void displayNameAsc() {
		Collections.sort(keyList, sortByName);
	}
	
	public void displayChangeDesc() {
		Collections.sort(keyList, sortByChange);
	}
	
	public void displayShareDesc() {
		Collections.sort(keyList, sortByShare);
	}
	
	public int updateShare(Scanner scanner) {

		System.out.print("Type a name for updating: ");
		String key = scanner.nextLine();
		
		if (map.containsKey(key) == false) {
			System.out.printf("%s does not exist!\n", key);

			return 0;
		} else {
			Language oldLanguage = map.get(key);
			System.out.printf("Python share: %.1f\n", oldLanguage.getShare());
			System.out.print("Type a new share: ");
			double share = scanner.nextDouble();
			scanner.nextLine();
			
			Language newLanguage = new Language(
					oldLanguage.getName(), 
					share,
					oldLanguage.getChange());
			
			map.put(key, newLanguage);
			keyList.remove(oldLanguage);
			keyList.add(newLanguage);
			System.out.printf("Share %.1f => %.1f\n", 
					oldLanguage.getShare(), 
					newLanguage.getShare());

			return 1;
		}
	}
}
