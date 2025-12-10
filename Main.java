package touhougame;
import javax.swing.*;

public class Main {

	public static void main(String[] args) {
		JFrame frame = new JFrame("Touhou Boss Fight");
		GamePanel panel = new GamePanel();
		frame.add(panel);
		frame.pack();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		panel.startGame();

	}

}
