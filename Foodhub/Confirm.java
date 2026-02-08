import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;

public class Confirm extends JFrame{
	
		private JLabel title,t1,t2,qntty,ttl,chose,name,img,address,phnnmbr;
		private JTextField nm,adrs,phn,total;
		private JComboBox<String> q;
		private JButton confirm,clrbtn,hmbtn;
		private JRadioButton p1,p2;
		private ImageIcon image1,icon;
		private Font f1,f2,f3,f4;
		
	
	Confirm(){

	
	
		ImageIcon icon=new ImageIcon(getClass().getResource("icon.png"));
		this.setIconImage(icon.getImage());
		
		
	    title=new JLabel("Submit Details & Confirm Your Order!");
		t1=new JLabel("Your Details:");
		t2=new JLabel("Ordering Details:");
		qntty=new JLabel("Select Quantity:");
		ttl=new JLabel("Your Total Bill :");
		chose=new JLabel("Chose Payment Method:");
		name = new JLabel("Enter Name:");
	    address=new JLabel("Pickup Address:");
		phnnmbr=new JLabel("Enter Number:");
	
		nm=new JTextField();
		adrs=new JTextField();
		phn=new JTextField();
		total=new JTextField("Updated Soon");
		
		q=new JComboBox<>(new String[]{"1","2","3","4","5","6","7","8","9","10"});

		confirm=new JButton("Confirm Order");
		clrbtn =new JButton("Clear All");
		hmbtn= new JButton("Home");
		
		p1=new JRadioButton("Online Pay");
		p2=new JRadioButton("Cash On Delivery");
	
		f1 = new Font("Ariel",Font.BOLD,22);
		f2 = new Font("Ariel",Font.BOLD,23);
		f3 = new Font("Ariel",Font.BOLD,18);
		f4 = new Font("Ariel",Font.BOLD,30);
		
		title.setBounds(340,30,600,200);
		t1.setBounds(180,200,200,60);
		t2.setBounds(950,200,400,60);
		qntty.setBounds(850,250,200,80);
		ttl.setBounds(850,300,250,80);
		chose.setBounds(850,350,300,80);
		name.setBounds(70,250,200,80);
		address.setBounds(70,300,200,80);
		phnnmbr.setBounds(70,350,200,80);
		
		nm.setBounds(260,280,250,30);
		adrs.setBounds(260,325,250,30);
		phn.setBounds(260,375,250,30);
		total.setBounds(1050,325,160,30);
		q.setBounds(1050,275,100,30);
		
		confirm.setBounds(610,540,160,40);
		clrbtn.setBounds(430,540,130,30);
		hmbtn.setBounds(30,20,100,40);
		p1.setBounds(950,420,160,40);
		p2.setBounds(950,470,160,40);
		
		title.setForeground(Color.YELLOW);
		
		confirm.setBackground(Color.GREEN);
		clrbtn.setBackground(Color.RED);
		hmbtn.setBackground(Color.YELLOW);
		p1.setBackground(Color.ORANGE);
		p2.setBackground(Color.ORANGE);
		
	
		 image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\confirm.png");
		 img =new JLabel(image1);		 
		 img.setBounds(0,0,image1.getIconWidth(),image1.getIconHeight());
		
		clrbtn.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					nm.setText("");
					adrs.setText("");
					phn.setText("");
				}
		});
		
				
		hmbtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
				
				Home homepage =new Home();
				homepage.setVisible(true);
				dispose();
				
			}
			
			});
		
		confirm.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
				
				   String s=nm.getText();
				   String n=adrs.getText();
				   String p=phn.getText();
				   
				if(s.isEmpty()||n.isEmpty()|| p.isEmpty()){
				
                JOptionPane.showMessageDialog(null,"Please FiLL Up All Information!!","Failed",1);
				
				}
				
			else{
				
                JOptionPane.showMessageDialog(null,"Your Order is Confirm Successfully!!","Thanks for ordering..",1);
			    Home homepage =new Home();
				homepage.setVisible(true);
				dispose();			
			}	
				}
		});

		title.setFont(f4);
		t1.setFont(f4);
        t2.setFont(f4);
		qntty.setFont(f2);
		ttl.setFont(f2);
		chose.setFont(f2);
		name.setFont(f2);
		address.setFont(f2);
		phnnmbr.setFont(f2);
		nm.setFont(f3);
		adrs.setFont(f3);
		phn.setFont(f3);
		total.setFont(f3);
		
		confirm.setFont(f3);
		clrbtn.setFont(f2);
		hmbtn.setFont(f2);
		p1.setFont(f3);
		p2.setFont(f3);
		q.setFont(f2);
		
		name.setForeground(Color.WHITE);
		address.setForeground(Color.WHITE);
		phnnmbr.setForeground(Color.WHITE);
		qntty.setForeground(Color.WHITE);
		ttl.setForeground(Color.WHITE);
		chose.setForeground(Color.WHITE);
		p1.setForeground(Color.BLACK);
		p2.setForeground(Color.BLACK);
		
		add(title);
		add(t1);
		add(t2);
		add(qntty);
		add(ttl);
		add(chose);
		add(name);
		add(address);
		add(phnnmbr);
		add(nm);
		add(adrs);
		add(phn);
		add(total);
		add(q);
		add(confirm);
		add(clrbtn);
		add(hmbtn);
		add(p1);
		add(p2);
        add(img);
		
		setSize(1350,720);
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setLocationRelativeTo(null);
		
			}
	
	
	public static void main(String[] args){
		
		Confirm cnfrm =new Confirm();
	
		
	}
}