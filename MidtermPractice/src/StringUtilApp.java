import java.util.Scanner;

public class StringUtilApp {
	public static void main(String[] args) {
		int option;
		int found;
		int start;
		int end;
		String search;
		String replacement;
		String replaceText;
		String slicedText;
		String text =
				"Java was originally developed by James Gosling at Sun Microsystems." +
				"It was released in May 1995 as a core component of Sun's Java platform." +
				"Sun had relicensed most of its Java technologies under the GPL-2.0-only license.";
		
		Scanner scanner = new Scanner(System.in);
		StringUtil stringUtil = new StringUtil();
		
		while(true) {
			
			System.out.println("----------------------------------------");
			System.out.println("1. Search a word");
			System.out.println("2. Replace a word");
			System.out.println("3. Slice a String");
			System.out.println("0. Quit");
			System.out.println("----------------------------------------");
			
			System.out.print("Choose a number: ");
			option = scanner.nextInt();
			scanner.nextLine();
			if (option == 0)  {
				System.out.println("Quit Program");
				break;
			}

			
			switch(option) {
				case 1:
					System.out.print("Type a search word: ");
					search = scanner.nextLine();
					found = stringUtil.getWordCount(text, search);
					System.out.println(search + " found: " + found + " times");
					break;
				case 2:
					System.out.print("Type two words(searchword replacement): ");
					search = scanner.next();
					replacement = scanner.next();
					scanner.nextLine();
					replaceText = stringUtil.replaceWord(text, search, replacement);
					System.out.println(replaceText);
					break;
				case 3:
					System.out.print("Type a range(start ~ end): ");
					start = scanner.nextInt();
					end = scanner.nextInt();
					scanner.nextLine();
					System.out.printf("start: %d, end: %d, len: %d\n", start, end, text.length());
					if (start >= end || start < 0 || end > text.length() -1) {
						System.out.println("Index is out of range!");
						break;
					} else {
						slicedText = stringUtil.sliceString(text, start, end);
						System.out.println("Sliced String: " + slicedText);
					}
			}
			scanner.close();
		}
	}
}
