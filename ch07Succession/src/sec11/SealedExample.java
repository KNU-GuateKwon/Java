package sec11;


public class SealedExample {
	public void printWork(Person p) {
		p.work();
	}
	
	public static void main(String[] args) {
		Person p = new Person();
		Employee e = new Employee();
		Manager m = new Manager();
		Director d = new Director();
		/*
			Person p = new Person();
			Employee e = new Employee();
			Manager m = new Manager();
			Director d = new Director();
			
			printWork(p);
			printWork(e);
			printWork(m);
			printWork(d);

			이렇게 사용해도 전혀 무방
			현재 work라는 메소드만 계속해서 overriding 되고 있기 때문.
			참조 변수 타입을 Person으로 제한하면서, 참조 객체는 서로 다른 객체를 참조하도록 하여,
			각 참조 변수들이 본인들의 객체의 메소드를 실행함.
		 */
		p.work();
		e.work();
		m.work();
		d.work();
	}
}
