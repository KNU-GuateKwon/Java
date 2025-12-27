package ch06Class.appConfig;

public class AppConfig {
	// 싱글톤 인스턴스 (클래스 로딩 시 1번 힙에 생성)
	private static final AppConfig INSTANCE = new AppConfig();
	
	// 여러 필드
	private String appName;
	private int maxUser;
	private boolean debugMode;
	
	private AppConfig() {
		this.appName = "MyApplication";
		this.maxUser = 100;
		this.debugMode = false;
	}
	
	public static AppConfig getInstance() {
		return INSTANCE;
	}
	public String getAppName() {
		return this.appName;
	}
	public int getMaxUser() {
		return this.maxUser;
	}
	public void setMaxUser(int maxUser) {
		this.maxUser = maxUser;
	}
	public boolean isDebugMode() {
		return this.debugMode;
	}
	public void enableDebug() {
		this.debugMode = true;
	}
	public void disableDebug() {
		this.debugMode = false;
	}
	
	public void printConfig() {
		System.out.println("AppName = " + appName);
		System.out.println("MaxUser = " + maxUser);
		System.out.println("DebugMode = " + debugMode);
	}
	
}
