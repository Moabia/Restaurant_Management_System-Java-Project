import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.io.*;

public class SignUp extends JFrame{
	
		private JLabel name,passlabel, img,passlabel2;
		private JTextField nm;
		private JPasswordField pass,pass2;
		private JButton confirm,clrbtn,backbtn;
		private ImageIcon image1;
		private Font f3,f1,f2;
		private ImageIcon icon;
	
	SignUp(){

	
	
		ImageIcon icon=new ImageIcon(getClass().getResource("icon.png"));
		this.setIconImage(icon.getImage());
		
		
	
		name = new JLabel("Create Username:");
		passlabel = new JLabel("Create Password:");
	    passlabel2=new JLabel("Confirm Password:");
		
		nm=new JTextField();
		pass=new JPasswordField();
		pass2=new JPasswordField();
		
		confirm=new JButton("Confirm");
		clrbtn =new JButton("Clear");
		backbtn= new JButton("Back");
	
		f3 =  new Font("Ariel",Font.BOLD,18);
		f1 =  new Font("Ariel",Font.BOLD,22);
		f2 =  new Font("Ariel",Font.BOLD,23);
		
		name.setBounds(700,180,250,80);
		passlabel.setBounds(700,220,250,80);
		passlabel2.setBounds(700,260,250,80);
		nm.setBounds(930,205,250,30);
		pass.setBounds(930,245,250,30);
		pass2.setBounds(930,285,250,30);
		
		confirm.setBounds(950,400,140,30);
		clrbtn.setBounds(800,400,120,30);
		backbtn.setBounds(880,450,100,40);
		
		confirm.setBackground(Color.GREEN);
		clrbtn.setBackground(Color.RED);
		backbtn.setBackground(Color.YELLOW);
		
		 image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\user.jpg");
		 img =new JLabel(image1);		 
		 img.setBounds(0,0,image1.getIconWidth(),image1.getIconHeight());
		
		clrbtn.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					nm.setText("");
					pass.setText("");
					pass2.setText("");
				
				}
		});
		
				
		backbtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
				Login frame =new Login();
				frame.setVisible(true);
				dispose();
				
			}
			
			});
	
	confirm.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent e){
		    String a1 =pass.getText();
            String a2 = pass2.getText();
            String a3 =nm.getText(); 
        if(a1.isEmpty()&&a2.isEmpty()&&a3.isEmpty()){
			
			JOptionPane.showMessageDialog(null,"Create Username & Password","Error",1);
		}

		else{ try(FileWriter newFile = new FileWriter("D:\\project\\Foodhub\\"+nm.getText()+".txt",true)){

            if(a1.equals(a2)){
                newFile.write(a3+"\t"+a2);
                JOptionPane.showMessageDialog(null, "Account Created Successfully");
                dispose();
                System.out.println("Written");
                Login frame =new Login();
                frame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Password Not Match");
            }
        }
		catch(IOException ioe) {
            System.out.println("Something went wrong!");
        }
    }}
});

		
		name.setFont(f1);
		passlabel.setFont(f1);
		passlabel2.setFont(f1);
		nm.setFont(f3);
		pass.setFont(f3);
		pass2.setFont(f3);
		
		confirm.setFont(f2);
		clrbtn.setFont(f2);
		backbtn.setFont(f2);
		
		name.setForeground(Color.WHITE);
		passlabel.setForeground(Color.WHITE);
		passlabel2.setForeground(Color.WHITE);
		
		add(name);
		add(passlabel);
		add(passlabel2);
		add(nm);
		add(pass);
		add(pass2);
		add(confirm);
		add(clrbtn);
		add(backbtn);
        add(img);
		
		setSize(1350,720);
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setLocationRelativeTo(null);
		
			}
	
	
	public static void main(String[] args){
		
		SignUp signup =new SignUp();
	
		
	}
}