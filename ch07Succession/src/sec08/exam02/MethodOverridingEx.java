package sec08.exam02;

public class MethodOverridingEx {
	static void paint(Shape p) {
		if (p instanceof Shape) 
			System.out.print("Shape object-");
		if (p instanceof Line) 
			System.out.print("Line object-");
		if (p instanceof Rect) 
			System.out.print("Rect object-");
		if (p instanceof Circle) 
			System.out.print("Circle object-");
		
		p.draw();
	}
	
	public static void main(String[] args) {
		Line line = new Line();
		paint(line);
		paint(new Shape());
		paint(new Line());
		paint(new Rect());
		paint(new Circle());

	}
}
