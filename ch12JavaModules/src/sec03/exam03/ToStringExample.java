package sec03.exam03;

public class ToStringExample {

	public static void main(String[] args) {
		SmartPhone myPhone = new SmartPhone("삼성전자", "안드로이드");
		
		String strObj = myPhone.toString();
		System.out.println(strObj);
		
		System.out.println(myPhone); 
		// 자동적으로 SmartPhone의 toString 메소드 호출
		// 원래는 Object 클래스를 상속받으니까 자동적으로, 해당 클래스의 toString을 호출해서 출력하는데,
		// 지금은 overriding 이 되어 있으니까 해당 함수를 호출한다.
	}

}
