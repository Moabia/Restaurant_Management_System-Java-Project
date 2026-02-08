import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.util.Scanner;

public class Delete extends JFrame{
	
		private JLabel title,namelabel,passlabel, img;
		private JTextField textfield;
		private JPasswordField passfield;
		private JButton back,dlt;
		private ImageIcon image1;
		private Font f,f1,f2;
		private ImageIcon icon;
	
	Delete(){

	
	
		ImageIcon icon=new ImageIcon(getClass().getResource("icon.png"));
		this.setIconImage(icon.getImage());
		
	
		title =new JLabel("Want To Delete Your Account?");
		namelabel = new JLabel("Enter Username:");
		passlabel = new JLabel("Enter Password:");
		
		textfield=new JTextField();
		passfield=new JPasswordField();
		
	    back =new JButton("back");
		dlt =new JButton("Delete");
		
		 image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\dlt.png");
		 img =new JLabel(image1);		 
		 img.setBounds(0,0,image1.getIconWidth(),image1.getIconHeight());
		
		f =  new Font("Ariel",Font.BOLD,27);
		f1 =  new Font("Ariel",Font.BOLD,22);
		f2 =  new Font("Ariel",Font.BOLD,23);
		
		textfield.setBounds(800,329,180,30);
		passfield.setBounds(800,375,180,30);
		
		back.setBounds(820,430,110,30);
		dlt.setBounds(690,430,110,30);
		
		
		back.setBackground(Color.GREEN);
		dlt.setBackground(Color.ORANGE);
		
		namelabel.setBounds(600,323,190,45);
		passlabel.setBounds(600,365,190,45);
		
		title.setBounds(550,250,800,50);
		
		add(title);
		
		add(namelabel);
		add(passlabel);
		add(textfield);
		add(passfield);
		add(back);
		add(dlt);
		add(img);

		back.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
			    Login frame =new Login();
				frame.setVisible(true);
				dispose();
				}
		});
		
		dlt.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
						boolean matched = false;
				try{
						String s1 = textfield.getText();
						String s2 = passfield.getText(); 
						String s3 = s1.concat(".txt");  
						File file = new File(s3);
							boolean check = file.exists();
                    if (file.exists()) {
                        int r=JOptionPane.showConfirmDialog(null,"Are you sure you want to delete the file?","Confirm", JOptionPane.YES_NO_OPTION);
                        if (r==JOptionPane.YES_OPTION) {
                             if (file.delete()) {
                                JOptionPane.showMessageDialog(null,"File deleted successfully!");
                            
							  Login frame =new Login();
							  frame.setVisible(true);
							  dispose();
							
							} else {
                                JOptionPane.showMessageDialog(null,"Failed to delete the file!");
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(null,"File not found!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,"An error found");
                }
    }
});

		
		

		title.setFont(f);
		title.setForeground(Color.YELLOW);
		namelabel.setForeground(Color.WHITE);
		passlabel.setForeground(Color.WHITE);
		namelabel.setFont(f1);
		passlabel.setFont(f1);
		textfield.setFont(f1);
		back.setFont(f2);
		dlt.setFont(f2);
	
		
		pack();
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setLocationRelativeTo(null);
		
		
			}
	
	
	public static void main(String[] args){
		Delete dlte =new Delete();
		dlte.setSize(1350,720);
		
	}
}