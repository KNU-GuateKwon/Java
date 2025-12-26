
public class DiceSum {

	public static void main(String[] args) {
		int first, second;
		
		while(true) {
			first = (int)((Math.random() * 6) + 1);
			second = (int)((Math.random() * 6) + 1);
			int sum = first + second;
			
			System.out.printf("주사위(%d, %d) = %2d -> ", first, second, sum);
			if (sum == 5) {
				System.out.println("주사위의 합은 5입니다.");
				break;
			} else {
				System.out.println("다시 주사위를 던집니다.");
			}
		}
		
		System.out.println("프로그램 종료");
	}

}
