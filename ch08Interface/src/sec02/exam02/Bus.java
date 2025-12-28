package sec02.exam02;

import sec02.exam01.Vehicle;

public class Bus implements Vehicle {
	@Override
	public void run() {
		System.out.println("버스가 달립니다.");
	}
}
