// 2021115744 권구태

package q2;

import java.util.Scanner;

public class ShoppingApp {
	private static final int listNum = 6;
	private static final int cartMaxNum = 6;

	
	public static void printAllComputerProductList(ComputerProduct[] computerProducts) {
		System.out.println("	[컴퓨터 부품 목록]");
		System.out.println("-------------------------------");
		System.out.printf("%2s %15s %10s\n", "id", "name", "price");
		System.out.println("-------------------------------");
		
		for(ComputerProduct computerProduct : computerProducts) {
			computerProduct.printItem();
		}
	}
	
	public static void printAllCartItems(CartItem[] cartItems, int inCartNum) {
		int totalPriceInCartItem = 0;
		
		System.out.println("	[장바구니 목록]");
		System.out.println("-------------------------------");
		
		for(int i = 0; i < inCartNum; i++)  {
			cartItems[i].printCartItem();
			totalPriceInCartItem += cartItems[i].getPrice();
		}
		System.out.printf("총 합계: %,d원\n", totalPriceInCartItem);
	}
	
	public static void printPayment(CartItem[] cartItems, int inCartNum) {
		int totalPriceInCartItem = 0;
		
		if (inCartNum > 0) {
			System.out.println("	[결제 내역]");
			System.out.println("-------------------------------");
			
			for(int i = 0; i < inCartNum; i++)  {
				cartItems[i].printCartItem();
				totalPriceInCartItem += cartItems[i].getPrice();
			}
			System.out.printf("총 결제 금액: %,d원\n", totalPriceInCartItem);
			
			System.out.println("결제가 완료 되었습니다.");
		} else {
			System.out.println("결제할 항목이 없습니다.");
		}
	}

	public static void main(String[] args) {
		
		int options;
		int productNumber;
		int numOfProduct;
		int inCartNum = 0;
		
		ComputerProduct[] products = {
		new ComputerProduct(1, "Mouse", 15000),
		new ComputerProduct(2, "Keyboard", 25000),
		new ComputerProduct(3, "Monitor", 180000),
		new ComputerProduct(4, "Mouse Pad", 8000),
		new ComputerProduct(5, "Webcam", 45000),
		new ComputerProduct(6, "SSD", 150000)
		};
		CartItem[] cartItems = new CartItem[cartMaxNum];
		Scanner scanner = new Scanner(System.in);
		
		
		while(true) {
			
			System.out.println("-------------------------------\n"
					+ "1. 상품 목록 보기\n"
					+ "2. 장바구니에 상품 담기\n"
					+ "3. 장바구니 보기\n"
					+ "4. 결제하기\n"
					+ "0. 종료\n"
					+ "-------------------------------");
			
			System.out.print("메뉴 선택: ");
			options = scanner.nextInt();
			scanner.nextLine();
			
			if (options == 0) {
				System.out.println("프로그램을 종료합니다.");
				break;
			}
			
			switch(options) {
				case 1:
					printAllComputerProductList(products);
					break;
				case 2: {
					
					System.out.printf("상품 번호: ");
					productNumber = scanner.nextInt();
					scanner.nextLine();
					if (productNumber > listNum || productNumber < 1) {
						System.out.println("잘못된 상품번호 입니다. (1~6)");
						break;
					} else {
						System.out.printf("수량: ");
						numOfProduct = scanner.nextInt();
						scanner.nextLine();
						
						if (numOfProduct < 1) {
							System.out.println("잘못된 수량 입력입니다.");
							break;
						} else {
							if (inCartNum >= cartMaxNum) {
								System.out.println("장바구니가 가득 찼습니다.");
							} else {
								cartItems[inCartNum++] = new CartItem(
									products[productNumber - 1].getName(), 
									products[productNumber - 1].getPrice(),
									numOfProduct
								);
								System.out.println("장바구니에 상품이 추가되었습니다.");
							}
						}
					}
					break;
				}
				case 3: {
					System.out.println();
					printAllCartItems(cartItems, inCartNum);
					break;
				}
				
				case 4: {
					printPayment(cartItems, inCartNum);
					cartItems = new CartItem[cartMaxNum];
					inCartNum = 0;
					break;
				}
				
				default: {
					System.out.println("잘못된 옵션입니다.");
					break;
				}
			}
		}
		
		scanner.close();
	}
	
	
}

class ComputerProduct {
	private int id;
	private int price;
	private String name;
	
	public ComputerProduct() {};
	
	public ComputerProduct(int id, String name, int price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public void printItem() {
		System.out.printf("%2d %15s %,10d\n", getId(), getName(), getPrice());
	}
	
	public int getId() {
		return this.id;
	}
	
	public int getPrice() {
		return this.price; 
	}
	
	public String getName() {
		return this.name;
	}
}

class CartItem {
	private String name;
	private int price;
	private int num;
	
	public CartItem(String name, int price, int num) {
		this.name = name;
		this.price = price;
		this.num = num;
	}
	
	public void printCartItem() {
		System.out.printf("%10s x %3d개 = %,10d\n", getName(), getNum(), getPrice());
	}
	
	public String getName() {
		return this.name;
	}
	public int getPrice() {
		return this.price * getNum();
	}
	public int getNum() {
		return this.num;
	}
	
}
