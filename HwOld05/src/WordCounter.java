import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class WordCounter {
	String filename;
	HashMap<String, Integer> map = new HashMap<String, Integer>();
	ArrayList<Word> list = new ArrayList<Word>();
	int wordCount;
	Reader reader = null;	
	String line;
	
	
	public WordCounter(String filename) {
		this.filename = filename;
	}
	
	
	public static Comparator<Word> sortByNum = new Comparator<Word>() {
		@Override
		public int compare(Word wc1, Word wc2) {
			if (wc1.getCount() > wc2.getCount()) {
				return -1;
			} else if (wc1.getCount() == wc2.getCount()) {
				return 0;
			} else {
				return 1;
			}
		}
	};
	
	public void readFile() {
		try {
			BufferedReader br = new BufferedReader(new FileReader(filename));
			while((line = br.readLine()) != null) {
				String[] tokens = line.split(" ");
				for (int i = 0; i < tokens.length; i++) {
					if (map.get(tokens[i].toLowerCase()) == null) {
						map.put(tokens[i].toLowerCase(), 1);
					} else {
						map.put(tokens[i].toLowerCase(), map.get(tokens[i].toLowerCase()) + 1);
					}
				}
			}
			br.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public void writeFile() {
		try {
			BufferedWriter br = new BufferedWriter(new FileWriter("output.txt"));
			int count = 0;
			
			for(Word word : list) {
				String writeText = String.format("[%20s]:%2d\t\t", word.word, word.count);
				br.write(writeText);
				
				count++;
				if (count % 4 == 0)
					br.newLine();
			}

			br.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
	
//	public void clearMap() {
//		map.clear();
//	}
	
//	public void InsertListToMap() {
//		for(Word word : list) {
//			map.put(word.getWord(), word.getCount());
//		}
//	}
	
//	public void displayResult() {
//		int count = 0;
//		Set<String> keySet = map.keySet();
//		Iterator<String> keyIterator = keySet.iterator();
//		while(keyIterator.hasNext()) {
//			String k = keyIterator.next(); // 키 얻고 
//			Integer v = map.get(k); // 그 키로 값 얻기 
//			System.out.printf("[%15s]:%2d\t\t", k, v);
//			count++;
//			if (count % 4 == 0)
//				System.out.println();
//		}
//	}
	
	
	
	public void displayResult() {
		int count = 0;

		for(Word word : list) {
			System.out.printf("[%15s]:%2d\t\t", word.getWord(), word.getCount());

			count++;
			if (count % 4 == 0)
				System.out.println();
		}
	}
	
	public void sortMap() {
		Set<String> keySet = map.keySet();
		Iterator<String> keyIterator = keySet.iterator();

		while(keyIterator.hasNext()) {
			String k = keyIterator.next(); // 키 얻고 
			Integer v = map.get(k); // 그 키로 값 얻기 
			Word word = new Word(k, v);
			list.add(word);
		}
		
		Collections.sort(list, sortByNum);
	}
}
