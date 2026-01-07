package sec02.generic;

public class GenericStack<T> {
	int tos;
	Object[] stack;
	int size;
	
	public GenericStack(int size) {
		tos = 0;
		this.size = size;
		stack = new Object[size];
	}
	
	public void push(T item) {
		if (tos == this.size) return;
		
		stack[tos++] = item;
	}
	
	public T pop() {
		if (tos == 0) return null;
		
		return (T)stack[--tos];
	}
	
	public int getSize() {
		return tos;
	}
}
