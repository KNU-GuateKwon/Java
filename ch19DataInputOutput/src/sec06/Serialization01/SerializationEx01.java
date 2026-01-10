package sec06.Serialization01;

import java.io.*;
import java.util.Date;


public class SerializationEx01 {

	public static void main(String[] args) throws Exception {
		ObjectInputStream in = null;
		ObjectOutputStream out = null;
		
		try {
			// Serialization
			out = new ObjectOutputStream(new FileOutputStream("object.dat"));
			out.writeObject(new Date());
			
			// Deserialization
			in = new ObjectInputStream(new FileInputStream("object.dat"));
			Date d = (Date)in.readObject();
			System.out.println(d);
			
		} catch(IOException e) {
			System.out.println("IOException" + e);
		} catch(ClassNotFoundException e) {
			System.out.println("ClassNotFoundException 발생");
		} finally {
			out.close();
			in.close();
		}
	}

}
