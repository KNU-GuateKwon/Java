package sec01.exam01;

public class PhoneInterfaceExample {

	public static void main(String[] args) {
		FeaturePhone phone = new FeaturePhone();
		
		phone.printLogo();
		phone.sendCall();
		phone.receiveCall();
		phone.flash();
		System.out.println();
		
		SmartPhone smartPhone = new SmartPhone();
		smartPhone.printLogo();
		smartPhone.sendCall();
		smartPhone.play();
		System.out.println("3과 5를 더하면 " + smartPhone.calculate(3,  5));
		smartPhone.schedule();
		System.out.println("Timeout값: " + PhoneInterface.TIMEOUT);
		
	}

}
