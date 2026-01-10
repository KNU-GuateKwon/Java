package sec03.Charset;

import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.nio.charset.Charset;

public class CharConverterFileWriterReader {

	public static void main(String[] args) {
		try {
			write("문자 변환 스트림을 사용합니다.");
			String data = read();
			System.out.println("FileReader test.txt 읽기: " + data);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void write(String str) throws FileNotFoundException, IOException {
		FileWriter fileWriter = new FileWriter("test1.txt", Charset.forName("UTF-8"));
		
		fileWriter.write(str);
		fileWriter.flush();
		fileWriter.close();
		System.out.println("FileWriter test1.txt 저장 완료");
	}
	
	public static String read() throws FileNotFoundException, IOException {
		FileReader fileReader = new FileReader("test1.txt", Charset.forName("UTF-8"));
		
		char[] data = new char[100];
		
		int num = fileReader.read(data);
		fileReader.close();
		String str = new String(data, 0, num);
		return str;
	}
 
}
