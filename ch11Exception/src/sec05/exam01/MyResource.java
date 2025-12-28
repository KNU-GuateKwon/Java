package sec05.exam01;

public class MyResource implements AutoCloseable { // AutoCloseable 인터페이스 구현
	private String name;
	public MyResource(String name) {
		this.name = name;	
		System.out.println("[MyResource(" + this.name + ") 열기]");
	}
	public String read1() {
		System.out.println("[MyResource(" + this.name + ") 읽기]");
		return "100";
	}
	public String read2() {
		System.out.println("[MyResource(" + this.name + ") 읽기]");
		return "abc";
	}
	
	@Override
	public void close() throws Exception {
		// 꼭 예외가 발생해야만 close 하는 것이 아니라 블록 종료 시점에 자동으로 resource close 
		System.out.println("[MyResource(" + this.name + ") 닫기]");
	}

}
