

public class IfDiceExample {

	public static void main(String[] args) {
		for (int i =  0; i < 10; i++) {
			double dnum = Math.random();
			System.out.println(dnum);
			System.out.println((int)dnum);
			int num = (int)(dnum * 6) + 1;

			if (num == 1) {
				System.out.println("1번이 나왔습니다.");
			} else if (num == 2) {
				System.out.println("2번이 나왔습니다.");
			} else if (num == 3) {
				System.out.println("3번이 나왔습니다.");
			} else if (num == 4) {
				System.out.println("4번이 나왔습니다.");
			} else if (num == 5) {
				System.out.println("5번이 나왔습니다.");
			} else if (num == 6) {
				System.out.println("6번이 나왔습니다.");
			}
		}
	}

}
