package sec04.BufferStream;

import java.io.*;

public class BufferExample {

	public static void main(String[] args) {
		String originalFilePath1 = "originalFile1.jpg";
		String targetFilePath1 = "targetFile1.jpg";
		
		String originalFilePath2 = "originalFile2.jpg";
		String targetFilePath2 = "targetFilePath2.jpg";
		
		try {
			FileInputStream fis = new FileInputStream(originalFilePath1);
			FileOutputStream fos = new FileOutputStream(targetFilePath1);

			
			FileInputStream fis2 = new FileInputStream(originalFilePath2);
			FileOutputStream fos2 = new FileOutputStream(targetFilePath2);
			
			BufferedInputStream bis = new BufferedInputStream(fis2);
			BufferedOutputStream bos = new BufferedOutputStream(fos2);
			
			long nonBufferTime = copy(fis, fos);
			System.out.println("버퍼 미사용:\t" + nonBufferTime + "ns");
			
			long bufferTime = copy(bis, bos);
			System.out.println("버퍼 사용:\t" + bufferTime + "ns");
			
			fis.close();
			fos.close();
			bis.close();
			bos.close();
			

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static long copy(InputStream is, OutputStream os) throws IOException {
		long start = System.nanoTime();
		
		while(true ) {
			int data = is.read();
			if (data == -1) break;
			os.write(data);
		}
		os.flush();
		long end = System.nanoTime();
		return (end-start);
	}
}
