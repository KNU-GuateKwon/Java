package sec09;

public class InstanceofExample {
	public static void personInfo(Person person) {
		System.out.println("name: " + person.name);
		person.walk();
		
		if (person instanceof Student) {
			Student student = (Student) person; // 참조 변수의 타입을 변화 시키는 코드
			
			System.out.println("studentNo: " + student.studentNo);
			student.study();
		}
		if(person instanceof Student student) {
			/*
			if (person instanceof Student) {
				Student student = (Student) person;
			} 와 완벽히 동일하게 컴파일 되는 코드
			 */
			System.out .println("studentNo: " + student.studentNo);
			student.study();
		}
	}
	public static void main(String[] args) {
		Person p1 = new Person("홍길동");
		personInfo (p1);
		System.out .println();
		Person p2 = new Student("김길동", 10);
		personInfo(p2);
	}
}
