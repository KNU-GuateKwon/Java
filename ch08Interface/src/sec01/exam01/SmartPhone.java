package sec01.exam01;

public class SmartPhone extends PDA implements MusicPhoneInterface {
	
	@Override
	public void sendCall() {
		System.out.println("따르릉따르릉");
	}
	@Override
	public void receiveCall() {
		System.out.println("전화 왔어요.");
	}
	@Override
	public void play() {
		System.out.println("음악 연주합니다.");
	}
	@Override
	public void stop() {
		System.out.println("음악 중단합니다.");
	}
	@Override
	public void sendSMS() {
		System.out.println("문자를 보냅니다.");
	}
	@Override
	public void receiveSMS() {
		System.out.println("문자 왔어요.");
	}
	@Override
	public void playMP3RingTone() {
		System.out.println("playMP3RingTone.");
	}
	// 추가작성
	public void schedule() {
		System.out.println("일정 관리합니다.");
	}
}
