package sec06.Serialization02;

import java.io.*;
import java.io.IOException;
import java.util.ArrayList;


public class SerializationEx02 {
	String fileName = "userinfo.out";
	public SerializationEx02() {}
	
	public void writeUserInfoObject() {
		try {
			FileOutputStream fos = new FileOutputStream(fileName);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
			UserInfo u1 = new UserInfo("Alice", "1234", 21);
			UserInfo u2 = new UserInfo("Bob", "5678", 22);
			ArrayList<UserInfo> list = new ArrayList<UserInfo>();
			list.add(u1);
			list.add(u2);
			
			oos.writeObject(u1);
			oos.writeObject(u2);
			oos.writeObject(list);
			
			oos.close();
			fos.close();
			System.out.printf("UserInfo 객체 %s 파일로 저장\n", fileName);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public void readUserInfoObject() {
		System.out.println("Read user info object");
		
		try {
			FileInputStream fis = new FileInputStream(fileName);
			ObjectInputStream ois = new ObjectInputStream(fis);
			
			UserInfo u1 = (UserInfo)ois.readObject();
			UserInfo u2 = (UserInfo)ois.readObject();
			
			ArrayList<UserInfo> list = new ArrayList<UserInfo>();
			
			list.add(u1);
			list.add(u2);
			
			System.out.println(u1);
			System.out.println(u2);
			System.out.println(list);
			
			ois.close();
			fis.close();

		} catch (IOException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		SerializationEx02 ex = new SerializationEx02();
		ex.writeUserInfoObject();
		ex.readUserInfoObject();
	}

}
