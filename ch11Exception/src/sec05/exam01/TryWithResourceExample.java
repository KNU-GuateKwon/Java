package sec05.exam01;

public class TryWithResourceExample {

	public static void main(String[] args) {
		try (MyResource res = new MyResource("A")) {
			String data = res.read1();
			int value = Integer.parseInt(data);
		} catch (Exception e) {
			System.out.println("예외 처리: " + e.getMessage());
		}
		System.out.println();
		
		try (MyResource res = new MyResource("B")) {
			String data = res.read2();
			int value = Integer.parseInt(data);
		} catch(Exception e) {
			System.out.println("예외 처리: " + e.getMessage());
		}
		
		System.out.println();
		
		MyResource res1 = new MyResource("A");
		MyResource res2 = new MyResource("B");
		
		try (res1; res2) { // res2부터 닫는다. 뒤에 나오는 resource 부터 닫음
			String data1 = res1.read1();
			String data2 = res2.read2();
		} catch (Exception e) {
			System.out.println("예외 처리: " + e.getMessage());
		}
	
	}

}
