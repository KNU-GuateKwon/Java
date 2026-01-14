// 2021115744 권구태
package p2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Resource {
	private String filename = "java_wiki.txt";
	private Semaphore sem1, sem2;
	private String line;
	private String entireStr;	
	private int findWordCount;
	BufferedReader br;
	
	
	public Resource() {
		try {
			br = new BufferedReader(new FileReader(filename));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		sem1 = new Semaphore(1);
		sem2 = new Semaphore(0);
		
		this.line = "";
		this.entireStr = "";
		this.findWordCount = 0;
	}
	

	public int Read(LineReader lineReader) {
		try {
			line = br.readLine();
			
			if (line == null) return 0;
			
			System.out.printf("%s:  %s\n",lineReader.getName(), line);
			entireStr = entireStr + line.toLowerCase();
		} catch (IOException e) {}
		return 1;
	}
	
	public int Read0(LineReader lineReader) {
		try {
			sem1.acquire();
			if (Read(lineReader) == 0) {
				sem2.release();
				return 0; 
			}
			sem2.release();
		} catch (InterruptedException e) {}
		return 1;
	 }

	 public int Read1(LineReader lineReader) {
		try {
			sem2.acquire();
			if (Read(lineReader) == 0) {
				sem1.release();
				return 0; 
			}
			sem1.release();
		} catch (InterruptedException e) {}
		return 1;
	}
	 
	public void findWord(Scanner scanner, String findWord) {
		int location = entireStr.indexOf(findWord);
		
		if (location != -1) {
			findWordCount++;
			while(true) {
				location = entireStr.indexOf(findWord, location + findWord.length());
				if (location == -1) break;
				else findWordCount++;
			}
		}
		
		displayResult(findWord, findWordCount);
	}
	
	public void displayResult(String findWord, int findWordCount) {
		System.out.println("--------------------------------");
		System.out.println("Threads finished");
		System.out.printf("검색 단어 %s: %d\n", findWord, findWordCount);
		System.out.println("--------------------------------");
	}
}
