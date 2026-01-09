package sec03.ReferenceOfMethodObject;

@FunctionalInterface
interface MyInterface {
	public Student get(String name);
}

class Student {
	private String name;
	public Student(String name) {
		this.name = name;
		System.out.println("The name of the student is: " + name);
	}
}

public class RefConstructor {

	public static void main(String[] args) {
		MyInterface ref1 = new MyInterface() {
			@Override
			public Student get(String name) {
				Student s1 = new Student(name);
				return s1;
			}
		};
		ref1.get("Alice");
		
		MyInterface ref2 = (name) -> new Student(name);
		ref2.get("Bob");
		
		MyInterface ref3 = Student::new;
		ref3.get("Charlie");
	}

}
