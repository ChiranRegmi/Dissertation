import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


class SwingDemo implements ActionListener{
	//properties
 JFrame frame;
 JTextField txtNum1,txtNum2;
 JLabel lNum1,lNum2;
 JButton btnAdd,btnSub,loop;
 
 public SwingDemo() {
	frame=new JFrame();
	txtNum1=new JTextField(20);
	txtNum2=new JTextField(20);
	lNum1=new JLabel("First Number");
	lNum2=new JLabel("Second Number");
	btnAdd=new JButton("Add");
	btnSub=new JButton("Subtract");
	loop=new JButton("Loop");
	frame.add(lNum1);
	frame.add(txtNum1);
	frame.add(lNum2);
	frame.add(txtNum2);
	frame.add(btnAdd);
	frame.add(btnSub);
	frame.add(loop);
	frame.setVisible(true);
	frame.setSize(350,350);
	frame.setLayout(new FlowLayout());
	frame.setResizable(false);
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	btnAdd.addActionListener(this);
	btnSub.addActionListener(this);
	loop.addActionListener(this);
}
 public static void main(String[] args) {
	new SwingDemo();
}
@Override
public void actionPerformed(ActionEvent e) {
	if(e.getSource()==btnAdd) {
		String  num1=txtNum1.getText();
		String  num2=txtNum2.getText();
		int n1=Integer.parseInt(num1);
		int n2=Integer.parseInt(num2);
		int sum=n1+n2;
		System.out.println(sum);
		
	}
	else if(e.getSource()==btnSub) {
		String  num2=txtNum2.getText();
		System.out.println(num2);
	}
	
	else if(e.getSource()==loop) {
		String  num1=txtNum1.getText();
		String  num2=txtNum2.getText();
		int n1=Integer.parseInt(num1);
		int n2=Integer.parseInt(num2);
		int sum=n1+n2;
		
		for(int i=0;i<=sum;i++) {
			System.out.println(i);
		}
	}
	
}
	
}

