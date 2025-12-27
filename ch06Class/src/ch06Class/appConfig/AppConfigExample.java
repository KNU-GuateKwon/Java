package ch06Class.appConfig;

public class AppConfigExample {

	public static void main(String[] args) {
		AppConfig config1 = AppConfig.getInstance();
		AppConfig config2 = AppConfig.getInstance();
		
		System.out.println(config1 == config2);
		config1.printConfig();

		config1.setMaxUser(200);
		config1.enableDebug();
		
		config2.printConfig();
	}

}
