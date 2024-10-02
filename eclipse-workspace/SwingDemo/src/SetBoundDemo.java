import javax.swing.JButton;
import javax.swing.JFrame;

public class SetBoundDemo {
	JButton A, B, C, D;
	JFrame frame;

	SetBoundDemo() {
		A=new JButton("A");
		B=new JButton("B");
		C=new JButton("C");
		D=new JButton("D");
		frame=new JFrame();
		frame.setVisible(true);
		frame.setLayout(null);
		frame.setSize(300, 300);
	    A.setBounds(100,100,50,40);
	    B.setBounds(200,100,50,40);
	    frame.add(A);
	    frame.add(B);

	}

	public static void main(String[] args) {
		new SetBoundDemo();

	}

}
