package sec01.exam01;

public interface MobilePhoneInterface extends PhoneInterface {
	void sendSMS(); // public static 생략 되어 있음. 클래스에서는 생략하면 default가 붙지만 interface에서는 public static이 붙음
	void receiveSMS();
}
