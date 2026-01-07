package sec09.exam01;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URI;


class HttpGetThread extends Thread {
	String urlString;
	SimpleThreadCallbackEx caller;
	
	public HttpGetThread(String url, SimpleThreadCallbackEx obj) {
		this.urlString = url;
		this.caller = obj;
	}
	
	public void run() {
		String line = "";
		try {
			URL url = new URI(urlString).toURL();
			HttpURLConnection httpConn = (HttpURLConnection)url.openConnection();
			int responseCode = httpConn.getResponseCode();
			
			if (responseCode == HttpURLConnection.HTTP_OK)  {
				InputStreamReader inReader = new InputStreamReader(httpConn.getInputStream(), "utf-8");
				BufferedReader reader = new BufferedReader(inReader);
				
				while((line = reader.readLine()) != null) {
					caller.updateProgress(line);
					Thread.sleep(10);
				}
				
				caller.getThreadResult("Done");
				httpConn.disconnect();
				inReader.close();
				reader.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

public class SimpleThreadCallbackEx {
	HttpGetThread httpGetThread;
	public SimpleThreadCallbackEx(String url) {
		httpGetThread = new HttpGetThread(url, this);
		httpGetThread.start();
	}
	
	public void updateProgress(String line) {
		System.out.println(line);
	}
	
	public void getThreadResult(String msg) {
		if (msg.equals("Done")) {
			System.out.println("Http Connection Disconnected");
		}
	}
	
	public static void  main(String[] args) {
		String url = "https://finance.naver.com";
		SimpleThreadCallbackEx obj = new SimpleThreadCallbackEx(url);
		
		try {
			obj.httpGetThread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("HttpGetThread terminated.");
	}
}
