package sec06.exam02;

public class UpcastingEx02 {
	public static void printObject(Animal objs[]) {
		for (Animal a : objs) {
			System.out.print(a.name + " -> ");
			a.nature(); // 메소드는 overriding 된 자식 메소드 호출
		}
	}

	public static void main(String[] args) {
		Animal animal = new Animal();
		animal.name = "BlueFish";
		
		Animal fish = new Animal();
		fish.name = "Whale";
		// fish.color = "Blue";

		Animal person = new Animal();
		person.name = "Person1";
		
		Animal animals[] = {animal, fish, person};
		printObject(animals);
	}

}
