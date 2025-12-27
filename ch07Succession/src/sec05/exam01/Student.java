package sec05.exam01;

public class Student extends Person {

	public Student() {}
	
	public void set() {
		age = 30;
		name = "홍길동";
		height = 175;
		// weight = 99;
		setWeight(99);
	}
}
