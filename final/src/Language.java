// 2021115744 권구태

public class Language {
	String name;
	double share;
	double change;
	
	public Language(String name, double share, double change) {
		this.name = name;
		this.share = share;
		this.change = change;
	}
	
	public String getName() {
		return this.name;
	}
	
	public double getShare() {
		return this.share;
	}
	
	public double getChange() {
		return this.change;
	}
	
	public String toString() {
		return String.format("%15s", getName()) + 
				String.format("%8s", getShare()) + "%" +
				String.format("%8s", getChange()) + "%";
	}

}
