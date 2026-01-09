package sec03.ReferenceOfMethodList;


public class Location {
	private double latitude;
	private double longitude;
	
	public Location(double latitude, double longitude) {
		this.latitude = latitude;
		this.longitude = longitude;
	}
	
	public Location values() {
		return this;
	}
}
