package sec01.exam01;

public class MyClass<T> {
	private T val;
	
	public void set(T val) {
		this.val = val;
	}
	
	public T get() {
		return this.val;
	}
}
