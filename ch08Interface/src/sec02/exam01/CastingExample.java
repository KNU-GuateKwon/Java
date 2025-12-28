package sec02.exam01;

public class CastingExample {

	public static void main(String[] args) {
		Vehicle vehicle = new Bus();
		
		vehicle.run();
		// vehicle.checkFare() 못쓴다.
		
		Bus bus = (Bus) vehicle;
		bus.run();
		bus.checkFare();
	}

}
