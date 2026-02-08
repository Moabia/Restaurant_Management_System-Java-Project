import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;

public class Home extends JFrame{
	
		private JLabel img;
		private JButton brkfst,lnch,dnnr,back,others,dlt;
		private ImageIcon image1;
		private Font f3,f1,f2;
		private ImageIcon icon;
	
	Home(){

	  	
		ImageIcon icon=new ImageIcon(getClass().getResource("icon.png"));
		this.setIconImage(icon.getImage());
		
		brkfst =new JButton("Breakfast");
		lnch=new JButton("Lunch");
		dnnr=new JButton("Dinner");
		back= new JButton("Back");
		others=new JButton("OTHERS");
		dlt=new JButton("Delete Account");
	
		
		image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\homepage.gif");
		img =new JLabel(image1);		 
		img.setBounds(0,0,1350,720);
		
		brkfst.setBounds(87,515,200,40);
		lnch.setBounds(450,515,200,40);
		dnnr.setBounds(810,515,200,40);
		back.setBounds(1170,600,120,40);
		others.setBounds(1100,350,200,70);
		dlt.setBounds(1100,30,220,50);
			
		f1 =  new Font("Ariel",Font.BOLD,22);
		f2 =  new Font("Ariel",Font.BOLD,23);
		f3 =  new Font("Ariel",Font.BOLD,18);
		
		brkfst.setFont(f2);
		lnch.setFont(f2);
		dnnr.setFont(f2);
	    back.setFont(f3);
		dlt.setFont(f1);
		others.setFont(f2);
		
		back.setForeground(Color.WHITE);
		dlt.setForeground(Color.BLACK);
		
		brkfst.setBackground(Color.YELLOW);
		lnch.setBackground(Color.YELLOW);
		dnnr.setBackground(Color.YELLOW);
	    back.setBackground(Color.RED);
		others.setBackground(Color.GREEN);
		dlt.setBackground(Color.ORANGE);
			
		back.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
				Login frame =new Login();
				frame.setVisible(true);
				dispose();
				
			}
			
			});
			
	    brkfst.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
			   BREAKFAST B = new BREAKFAST();
			   B.setVisible(true);
				dispose();
		    }
			});
			
		lnch.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
			Lunch lnc  =new Lunch();
		    lnc.setVisible(true);
				dispose();
		    }
			});
			
	    dnnr.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
			dinner dnr = new dinner();
		    dnr.setVisible(true);
				dispose();
		    }
			});
			
	    others.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
			JOptionPane.showMessageDialog(null,"Not Available At This Time!!","Stay with us",1);
		    }
			});
			
	 dlt.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
			    Delete dlte =new Delete();
				dlt.setVisible(true);
				dispose();
		    }
			});
			
		add(brkfst);
		add(lnch);
		add(dnnr);
		add(back);
		add(others);
		add(dlt);
		add(img);
		
		setSize(1350,720);
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setLocationRelativeTo(null);
		
			}
	
	
	public static void main(String[] args){
		
		Home homepage =new Home();
	
		
	}
}