import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;

public class Lunch extends JFrame{
	    private JTextField t1;
		private JLabel img,img1,img2,img3,img4,img5,img6;
		private JButton kacchi,mpolaw,teheri,bff,mttn,kchuri,back,home,search;
		private ImageIcon image,image1,image2,image3,image4,image5,image6;
		private Font f3,f1,f2;
		private ImageIcon icon;
	
	Lunch(){

	    ImageIcon icon=new ImageIcon(getClass().getResource("icon.png"));
		this.setIconImage(icon.getImage());
		
		t1=new JTextField();
		kacchi =new JButton("Kacchi");
		mpolaw=new JButton("Morog Polaw");
		teheri=new JButton("Teheri");
		bff= new JButton("Beef Curry");
		mttn=new JButton("Mutton Curry");
		kchuri=new JButton("Khichuri");
		back=new JButton("Back");
		home=new JButton("Home");
		search= new JButton("Search");
		
		t1.setBounds(480,30,150,30);
		kacchi.setBounds(120,300,140,40);
		mpolaw.setBounds(120,590,180,40);
		teheri.setBounds(570,300,140,40);
		bff.setBounds(570,590,140,40);
		mttn.setBounds(1000,300,160,40);
		kchuri.setBounds(1000,590,140,40);
		back.setBounds(1200,30,100,30);
		home.setBounds(80,38,100,30);
		search.setBounds(650,30,100,30);
		
		f1 =  new Font("Ariel",Font.BOLD,14);
		f2 =  new Font("Ariel",Font.BOLD,20);
	    f3 =  new Font("Ariel",Font.BOLD,18);
		
		t1.setFont(f2);
		kacchi.setFont(f2);
		mpolaw.setFont(f3);
		teheri.setFont(f2);
		bff.setFont(f3);
		mttn.setFont(f3);
		kchuri.setFont(f2);
		back.setFont(f2);
		home.setFont(f2);
		search.setFont(f2);
		
		home.setForeground(Color.WHITE);
		
		kacchi.setBackground(Color.GREEN);
		mpolaw.setBackground(Color.GREEN);
		teheri.setBackground(Color.GREEN);
		bff.setBackground(Color.GREEN);
		mttn.setBackground(Color.GREEN);
		kchuri.setBackground(Color.GREEN);
		back.setBackground(Color.YELLOW);
		home.setBackground(Color.BLACK);
		search.setBackground(Color.ORANGE);
		
		add(t1);
		add(kacchi);
		add(mpolaw);
		add(teheri);
		add(bff);
		add(mttn);
		add(kchuri);
		add(back);
		add(home);
		add(search);
		
		image=new ImageIcon("D:\\project\\Foodhub\\photos\\bg.png");
		img=new JLabel(image);
		img.setBounds(0,0,1350,720);
		
		image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\kacchi.gif");
		img1 =new JLabel(image1);		 
		img1.setBounds(60,100,270,180);
		
		image2 = new ImageIcon("D:\\project\\Foodhub\\photos\\morog.gif");
		img2 =new JLabel(image2);		 
		img2.setBounds(60,390,270,180);
		
		image3 = new ImageIcon("D:\\project\\Foodhub\\photos\\teheri.gif");
		img3 =new JLabel(image3);		 
		img3.setBounds(510,100,270,180);
		
		image4 = new ImageIcon("D:\\project\\Foodhub\\photos\\beef.gif");
		img4 =new JLabel(image4);		 
		img4.setBounds(510,390,270,180);
		
		image5 = new ImageIcon("D:\\project\\Foodhub\\photos\\mutton.gif");
		img5 =new JLabel(image5);		 
		img5.setBounds(940,100,270,180);
		
		image6 = new ImageIcon("D:\\project\\Foodhub\\photos\\kichuri.gif");
		img6 =new JLabel(image6);		 
		img6.setBounds(940,390,270,180);
		
		add(img1);
		add(img2);
		add(img3);
		add(img4);
		add(img5);
		add(img6);
		add(img);
		
		kacchi.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		mpolaw.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		teheri.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		
		bff.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		mttn.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		kchuri.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		
		 search.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					String searchText= t1.getText().toLowerCase();
					boolean a=kacchi.getText().toLowerCase().contains(searchText);
					kacchi.setVisible(a);
					img1.setVisible(a);	
				}
		});
		
		search.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					String searchText= t1.getText().toLowerCase();
					boolean b=mpolaw.getText().toLowerCase().contains(searchText);
					mpolaw.setVisible(b);
					img2.setVisible(b);	
				}
		});
			
        search.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					String searchText= t1.getText().toLowerCase();
					boolean c=teheri.getText().toLowerCase().contains(searchText);
					teheri.setVisible(c);
					img3.setVisible(c);	
				}
		});
		
		search.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					String searchText= t1.getText().toLowerCase();
					boolean d=bff.getText().toLowerCase().contains(searchText);
					bff.setVisible(d);
					img4.setVisible(d);	
				}
		});
		
		search.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					String searchText= t1.getText().toLowerCase();
					boolean e=mttn.getText().toLowerCase().contains(searchText);
					mttn.setVisible(e);
					img5.setVisible(e);	
				}
		});
		
		search.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					String searchText= t1.getText().toLowerCase();
					boolean f=kchuri.getText().toLowerCase().contains(searchText);
					kchuri.setVisible(f);
					img6.setVisible(f);	
				}
		});
		
		
				
		back.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
			Home homepage =new Home();
			homepage.setVisible(true);
		    dispose();
				
			}
			});
			
	    home.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				
			Home homepage =new Home();
			homepage.setVisible(true);
		    dispose();
				
			}
			});
	
		
		
		
	    setSize(1350,720);
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setLocationRelativeTo(null);
		
		
			}
	
	
	public static void main(String[] args){

	   Lunch lnc = new Lunch();
		
	
	}
}