import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.util.Scanner;

public class Login extends JFrame{
	
		private JLabel title,namelabel,passlabel, img;
		private JTextField textfield;
		private JPasswordField passfield;
		private JButton lgnbtn,clrbtn,sgnbtn;
		private ImageIcon image1;
		private Font f,f1,f2;
		private ImageIcon icon;
	
	Login(){

	
	
		ImageIcon icon=new ImageIcon(getClass().getResource("icon.png"));
		this.setIconImage(icon.getImage());
		
	
		title =new JLabel("Login and Enjoy!");
		namelabel = new JLabel("Enter Username:");
		passlabel = new JLabel("Enter Password:");
		
		textfield=new JTextField();
		passfield=new JPasswordField();
		
	    lgnbtn =new JButton("Log in");
		clrbtn =new JButton("Clear");
		sgnbtn=new JButton("Sign Up");
		
		 image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\foodhub.gif");
		 img =new JLabel(image1);		 
		 img.setBounds(0,0,image1.getIconWidth(),image1.getIconHeight());
		
		f =  new Font("Ariel",Font.BOLD,27);
		f1 =  new Font("Ariel",Font.BOLD,22);
		f2 =  new Font("Ariel",Font.BOLD,23);
		
		textfield.setBounds(700,329,180,30);
		passfield.setBounds(700,375,180,30);
		
		lgnbtn.setBounds(720,430,110,30);
		clrbtn.setBounds(590,430,110,30);
		sgnbtn.setBounds(640,480,150,30);
		
		lgnbtn.setBackground(Color.GREEN);
		clrbtn.setBackground(Color.ORANGE);
		sgnbtn.setBackground(Color.YELLOW);
		
		namelabel.setBounds(500,323,190,45);
		passlabel.setBounds(500,365,190,45);
		
		title.setBounds(550,250,400,50);
		
		add(title);
		
		add(namelabel);
		add(passlabel);
		add(textfield);
		add(passfield);
		add(lgnbtn);
		add(clrbtn);
		add(sgnbtn);
		add(img);

		clrbtn.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					textfield.setText("");
					passfield.setText("");
				}
		});
		
		lgnbtn.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
				
                boolean matched=false;

            try{
				String a1=textfield.getText();
				String a2=passfield.getText();
				String a3=a1.concat(".txt");
				
				File f=new File(a3);
				boolean check=f.exists();
				System.out.println(a3);
				
				if(check==true){
					FileReader fr= new FileReader(a3);
					BufferedReader br= new BufferedReader(fr);
					String line;
				
                    while((line=br.readLine())!=null){
					  if(line.equals(a1+"\t"+a2)){
						 matched=true;
                        break;						 
						  
					  }	
					}
				fr.close();
				if (matched){
					Home homepage =new Home();
					homepage.setVisible(true);
					dispose();
				  JOptionPane.showMessageDialog(null,"Successfully Log In","Welcome Sir",1);
				}
				else{
						JOptionPane.showMessageDialog(null,"Wrong Password","Warning",1);
				}
				}
				else{
		        	JOptionPane.showMessageDialog(null,"Wrong Username","Warning",1);	
				}
				}
				catch(Exception e1){
					
				System.out.println(e1);			
				}
					
				}
		});
		
		sgnbtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
				SignUp signup =new SignUp();
				signup.setVisible(true);
				dispose();
				
			}
			
			});

		title.setFont(f);
		title.setForeground(Color.YELLOW);
		namelabel.setForeground(Color.WHITE);
 		passlabel.setForeground(Color.WHITE);
		namelabel.setFont(f1);
		passlabel.setFont(f1);
		textfield.setFont(f1);
		lgnbtn.setFont(f2);
		clrbtn.setFont(f2);
		sgnbtn.setFont(f2);
		
		pack();
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setLocationRelativeTo(null);
		
		
			}
	
	
	public static void main(String[] args){
		Login frame =new Login();
		frame.setSize(1350,720);
		
	}
}