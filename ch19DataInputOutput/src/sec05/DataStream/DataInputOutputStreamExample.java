package sec05.DataStream;

import java.io.*;

public class DataInputOutputStreamExample {

	public static void main(String[] args) {
		
		try {
			OutputStream fos = new FileOutputStream("primitive.db");
			OutputStream dos = new DataOutputStream(fos);
			
			write(dos);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		try {
			InputStream fis = new FileInputStream("primitive.db");
			InputStream dis = new DataInputStream(fis);
			
			String[] readVals = read(dis);
			
			for (String readVal : readVals) {
				System.out.println(readVal);
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void write(OutputStream os) {
		if (os instanceof DataOutputStream dos) {
			try {
				dos.writeUTF("홍길동");
				dos.writeDouble(95.5);
				dos.writeInt(1);
				
				dos.writeUTF("꽉자바");
				dos.writeDouble(90.3);
				dos.writeInt(2);
				
				dos.flush(); dos.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static String[] read(InputStream is) {
		String[] strArr = new String[2];
		if (is instanceof DataInputStream dis) {
			try {
				for (int i = 0; i < 2; i++) {
					String name = dis.readUTF();
					double score = dis.readDouble();
					int order = dis.readInt();
					strArr[i] = name + " : " + score + " : " + order;
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return strArr;

	}
}
