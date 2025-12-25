package ch05Reference;

public class ArrayForEachExample01 {

	public static void main(String[] args) {
		int[] num = {1,2,3,4,5};
		int sum = 0;
		
		for (int n : num) {
			sum += n;
		}
		System.out.println("합은 " + sum);
		
		
		// enum
		enum Week {월, 화, 수, 목, 금, 토, 일}
		for (Week day: Week.values()) {
			System.out.print(day + "요일 ");
		}
		System.out.println();
		
		// 2차원 배열
		double score[][] = {{3.3, 3.4},
							{3.5, 3.6},
							{3.7, 4.0},
							{4.1, 4.2}};
		double sumEach = 0;
		int totalCount = 0;
		for(double[] year : score) {
			for(double term : year) {
				sumEach += term;
				totalCount++;
			}
		}
		
		System.out.println("4년 전체 평균 평점은 " + sumEach / totalCount);
	}

}
