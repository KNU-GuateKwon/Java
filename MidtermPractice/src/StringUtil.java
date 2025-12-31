
public class StringUtil {
	public StringUtil() {};
	
	public int getWordCount(String text, String search) {
		int count = 0;
		int location = text.indexOf(search);

		if (location == -1) {
			System.out.println(search + " is not found!\n");
			return 0;
		} 
		
		System.out.print("[");
		
		while(true) {
			if (location == -1) {
				break;
			} else {
				count++;
				System.out.print(location + ", ");
				
				location = text.indexOf(search, location + search.length());
			}
		}
		
		System.out.println("]\n");

		return count;
	}
	
	public String replaceWord(String text, String searchWord, String replacement) {
		boolean result = text.contains(searchWord);
		if (result) {
			return text.replace(searchWord, replacement);
		} else {
			System.out.println(searchWord + "is not found!");
			return "";
		}
	}
	
	public String sliceString(String text, int start, int end) {
		String sliceText = "";
		for (int i = start; i < end; i++) {
			sliceText += text.charAt(i);
		}
		
		return sliceText;
	}
}
