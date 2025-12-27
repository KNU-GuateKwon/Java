package sec06.exam01;

public class Child extends Parent {
	String job;
	int age;
	public Child(String job, int age) {
		this.job = job;
		this.age = age;
	}
	
	@Override
	public void method2() {
		System.out.println("Child-method2()");
	}
	public void method3() {
		System.out.println("Child-method3()");
	}
}
