package sec05.exam01;

import java.awt.*;
import javax.swing.*;

public class ThreadTimerEx extends JFrame {
	public ThreadTimerEx() {
		setTitle("thread를 상속받은 타이머 스레드 예제");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		JLabel timerLabel = new JLabel();
		timerLabel.setFont(new Font("Gothic", Font.ITALIC, 80));
		c.add(timerLabel);
		
		TimerThread thread = new TimerThread(timerLabel);
		
		setSize(300, 170);
		setVisible(true);
		
		thread.start();
	}

	public static void main(String[] args) {
		new ThreadTimerEx();
	}

}
