package sec09.exam01;

import java.text.DecimalFormat;

public class DecimalFormatExample {

	public static void main(String[] args) {
		double num = 1234567.891;
		
		DecimalFormat df;
		//정수자리까지 표기
		df = new DecimalFormat("#,###"); // 천 단위 쉼표 
		System.out.println(df.format(num)); // 정수 표현이니까 소수 반올림
		
		// 무조건 소수 첫째 자리까지 표기
		df = new DecimalFormat("#,###.0");
		System.out.println(df.format(num));
		
		df = new DecimalFormat("#.# %"); // % 이므로 num * 100
		System.out.println(df.format(num));

		df = new DecimalFormat("#.# ");
		System.out.println(df.format(num));
	}

}
