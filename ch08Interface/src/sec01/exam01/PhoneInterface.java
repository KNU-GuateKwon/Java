package sec01.exam01;

public interface PhoneInterface {
	public static final int TIMEOUT = 10000; 
	public abstract void sendCall(); // public abstract 생략 가능
	public abstract void receiveCall(); // public abstract 생략 가능
	public default void printLogo() { // default method
		System.out.println("** Phone **");
	}
}
