package sec09.callbackInterface;

import java.net.URL;
import java.net.URI;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;


class HttpGetThread extends Thread {
	String urlString;
	HttpGetCallbackInterface callback;
	
	public HttpGetThread(String url) {
		this.urlString = url;
	}
	
	public void setCallback(HttpGetCallbackInterface callback) {
		this.callback = callback;
	}
	
	public void run() {
		String line = "";
		try {
			URL url = new URI(urlString).toURL();
			HttpURLConnection httpConn = (HttpURLConnection)url.openConnection();
			httpConn.setRequestMethod("GET");
			int responseCode = httpConn.getResponseCode();
			
			if (responseCode == HttpURLConnection.HTTP_OK)  {
				InputStreamReader inReader = new InputStreamReader(httpConn.getInputStream(), "UTF-8");
				BufferedReader reader = new BufferedReader(inReader);
	
				while((line = reader.readLine()) != null) {
					callback.updateProgress(line);
					Thread.sleep(10);
				}
				
				DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				String dateString = dateFormat.format(new Date());
				callback.updateDate(dateString);
				httpConn.disconnect();
				inReader.close();
				reader.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}


public class CallbackInterfaceEx01 {
	String url;
	HttpGetThread httpGetThread;
	HttpGetCallbackInterface httpCallback;
	
	public CallbackInterfaceEx01(String url) {
		this.url = url;
		httpGetThread = new HttpGetThread(url);
		
		httpCallback = new HttpGetCallbackInterface() {
			@Override
			public void updateProgress(String line) {
				System.out.println(line);
			}
			
			@Override
			public void updateDate(String date) {
				System.out.println("Latest update datae: " + date);
			}
		};
		
		httpGetThread.setCallback(httpCallback);
		
		// callback interface 구현 및 등록 방법
		httpGetThread.setCallback(new HttpGetCallbackInterface() {
			@Override
			public void updateProgress(String line) {
				System.out.println(line);
			}
			
			@Override
			public void updateDate(String date) {
				System.out.println("Latest update date: " + date);
			}
		});
		
		httpGetThread.start();
	}
	
	public static void main(String[] args) {
		String url = "https://www.naver.com";
		new CallbackInterfaceEx01(url);
	}
}
