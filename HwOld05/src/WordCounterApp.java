
public class WordCounterApp {

	public static void main(String[] args) {
		WordCounter counter = new WordCounter("java.txt");
		counter.readFile();
		counter.sortMap();
		//counter.clearMap();
		//counter.InsertListToMap();
		counter.displayResult();
	}

}
