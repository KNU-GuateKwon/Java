package sec05.exam01;

import java.awt.*;
import javax.swing.*;


public class TimerThread extends Thread {
	private JLabel timerLabel;
	public TimerThread(JLabel timerLabel) {
		this.timerLabel = timerLabel;
	}
	
	public void run() {
		int n = 0;
		while(true) {
			timerLabel.setText(Integer.toString(n));
			n++;
			try {
				sleep(1000);
			} catch (InterruptedException e) {
				return;
			}
		}
	}
}
