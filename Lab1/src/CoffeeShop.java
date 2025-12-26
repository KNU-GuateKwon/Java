// 2021115744 권구태
import java.util.Scanner;

public class CoffeeShop {

	public static void main(String[] args) {
		int americano = 2000;
		int latte = 3000;
		int cappuccino = 3500;
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("아메리카노 판매 수: " );
		int americanoSell = scanner.nextInt();
		scanner.nextLine();
		System.out.print("카페라떼 판매 수: " );
		int latteSell = scanner.nextInt();
		scanner.nextLine();
		System.out.print("카푸치노 판매 수: " );
		int cappuccinoSell = scanner.nextInt();
		scanner.nextLine();

		int americanoSales = americano * americanoSell;
		int latteSales = latte * latteSell;
		int cappuccinoSales = cappuccino * cappuccinoSell;
		
		int totalSales = americanoSales + latteSales + cappuccinoSales;
		
		System.out.printf("총 매출은 %,d 입니다.", totalSales);

		scanner.close();
	}

}
