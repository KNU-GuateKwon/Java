
public class Location {
	private String city; // 도시명
	private double latitude; // 위도
	private double longitude; // 경도
	private String country; // 국가명
	private long population; // 인구수
	
	public Location(String city, double latitude, double longitude, String country, long population) {
		this.city = city;
		this.latitude = latitude;
		this.longitude = longitude;
		this.country = country;
		this.population = population;
	}
	
	public void setPopulation(long population) {
		this.population = population;
	}
	
	public String getCity() {
		return city;
	}
	
	public double getLatitude() {
		return latitude;
	}
	
	public double getLongitude() {
		return longitude;
	}
	
	public String getCountry() {
		return country;
	}
	
	public long getPopulation() {
		return population;
	}
	
	public String toString() {
		return String.format("[%15s/%20s] 위도: %6.2f, 경도: %6.2f, 인구수: %,15d 명",
				getCity(),
				getCountry(),
				getLatitude(),
				getLongitude(),
				getPopulation());
	}
}