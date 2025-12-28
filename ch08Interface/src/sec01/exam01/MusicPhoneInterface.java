package sec01.exam01;

public interface MusicPhoneInterface extends MobilePhoneInterface, MP3Interface {
	// interface는 다중 상속 가능
	void playMP3RingTone(); 
}
