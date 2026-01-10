package sec04.BufferReadLine;

import java.io.*;

public class ReadLineExample {

	public static void main(String[] args) {
		try {
			BufferedReader br = new BufferedReader(new FileReader("src/sec04/BufferReadLine/ReadLineExample.java"));
			
			int lineNo = 1;
			
			while(true) {
				String str = br.readLine();
				if (str == null) break;
				
				System.out.println(lineNo + "\t" + str);
				lineNo++;
			}
			
			br.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}