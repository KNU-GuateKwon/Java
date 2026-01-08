package sec03.exam01;

import java.util.Vector;

public class VectorParamEx {

	public static void printVector(Vector<Point> v) {
		for (int i = 0; i < v.size(); i++) {
			Point p = v.get(i);
			System.out.println(p);
		}
	}
	
	public static void main(String[] args) {
		Vector<Point> vector = new Vector<Point>();
		vector.add(new Point(2, 3));
		vector.add(new Point(-5, 20));
		vector.add(new Point(30, -8));
		
		printVector(vector);
	}

}
