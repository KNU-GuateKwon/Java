package sec03.exam04;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class VectorExample {
	
	public static void main(String[] args) {
		
		List<Board> list = new ArrayList<>();
		// List<Board> list = new Vector<>();
		
		Thread threadA = new Thread() {
			@Override
			public void run() {
				for (int i = 1; i <= 20; i++) {
					list.add(new Board("제목" + i, "내용" + i,
										"글쓴이" + i));
					
				}
			}
		};
		
		Thread threadB = new Thread() {
			@Override
			public void run() {
				for (int i = 21; i <= 40; i++) {
					list.add(new Board("제목" + i, "내용" + i,
										"글쓴이" + i));
					
				}
			}
		};
		
		
		threadA.start();
		threadB.start();
	
		try {
			threadA.join();
			threadA.join();
		} catch(Exception e) {
			
		}
		
		int size = list.size();
		System.out.println("총 객체 수: " + size);
		
		for (Board b: list) {
			System.out.println(b);
		}
	
	}

	

}
