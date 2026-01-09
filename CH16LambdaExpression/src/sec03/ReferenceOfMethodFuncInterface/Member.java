package sec03.ReferenceOfMethodFuncInterface;

public class Member {
	private int id;
	private String name;
	
	public Member(int id) {
		this.id = id;
		this.name = "anonymous";
		System.out.println("Member(id: " + this.id + ")");
	}
	
	public Member(int id, String name) {
		this.id = id;
		this.name = name;
		System.out.println("Member(id: " + this.id + ", name: " + this.name + ")");
	}
	
	public String toString() {
		return "{id: " + id + ", name: " + name + "}";
	}

}
