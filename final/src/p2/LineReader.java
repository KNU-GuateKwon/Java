// 2021115744 권구태
package p2;

public class LineReader extends Thread {
	Resource resource;

	public LineReader(Resource resource) {
		this.resource = resource;
	}
	
	public void run() {
		while(true) {
			if (getName().equals("Thread-0")) {
				if (resource.Read0(this) == 0) break;
			} else if (getName().equals("Thread-1")) {
				if (resource.Read1(this) == 0) break;
			}

			try {
				sleep(100);
			} catch (InterruptedException e) {}		
		}
	}
}
