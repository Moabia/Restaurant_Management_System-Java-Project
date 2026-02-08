import javax.swing.*;

import java.awt.*;

import java.awt.event.*;
 
public class dinner2 extends JFrame{

	    private JTextField t1;

		private JLabel img,img1,img2,img3,img4,img5;

		private JButton beef_kacchi,beef_bhuna,chicken_roast,morog_polao,back,home,search;

		private ImageIcon image,image1,image2,image3,image4,image5;

		private Font f3,f1,f2;



	dinner2(){
 
		t1=new JTextField();

		beef_kacchi=new JButton("Beef Kacchi ");

		beef_bhuna=new JButton("Beef Bhuna");

		chicken_roast=new JButton("Chicken Roast");

		morog_polao= new JButton("Morog Polao");

		back=new JButton("Back");

		home=new JButton("Home");

		search= new JButton("Search");

		t1.setBounds(480,30,150,30);

		beef_kacchi.setBounds(90,300,220,40);

		beef_bhuna.setBounds(90,590,220,40);

		chicken_roast.setBounds(540,300,220,40);

		morog_polao.setBounds(540,590,220,40);

		back.setBounds(1200,30,100,30);

		home.setBounds(80,38,100,30);

		search.setBounds(650,30,100,30);

		f1 =  new Font("Ariel",Font.BOLD,14);

		f2 =  new Font("Ariel",Font.BOLD,20);

	    f3 =  new Font("Ariel",Font.BOLD,18);

		t1.setFont(f2);

		beef_kacchi.setFont(f2);

		beef_bhuna.setFont(f3);

		chicken_roast.setFont(f2);

		morog_polao.setFont(f3);

		back.setFont(f2);

		home.setFont(f2);

		search.setFont(f2);

		home.setForeground(Color.WHITE);

		beef_kacchi.setBackground(Color.WHITE);

		beef_bhuna.setBackground(Color.WHITE);

		chicken_roast.setBackground(Color.WHITE);

		morog_polao.setBackground(Color.WHITE);

		back.setBackground(Color.YELLOW);

		home.setBackground(Color.BLACK);

		search.setBackground(Color.ORANGE);

		add(t1);

		add(beef_kacchi);

		add(beef_bhuna);

		add(chicken_roast);

		add(morog_polao);

		add(back);

		add(home);

		add(search);

		image=new ImageIcon("D:\\project\\Foodhub\\photos\\main.jpg");

		img=new JLabel(image);

		img.setBounds(0,0,1350,720);

		image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\beef_kacchi.jpg");

		img1 =new JLabel(image1);		 

		img1.setBounds(60,100,270,180);

		image2 = new ImageIcon("D:\\project\\Foodhub\\photos\\beef_bhuna.jpg");

		img2 =new JLabel(image2);		 

		img2.setBounds(60,390,270,180);

		image3 = new ImageIcon("D:\\project\\Foodhub\\photos\\chicken_roast.jpg");

		img3 =new JLabel(image3);		 

		img3.setBounds(510,100,270,180);

		image4 = new ImageIcon("D:\\project\\Foodhub\\photos\\morog_polao.jpg");

		img4 =new JLabel(image4);		 

		img4.setBounds(510,390,270,180);

        image5 = new ImageIcon("D:\\project\\Foodhub\\photos\\menu2.jpg");

		img5 =new JLabel(image5);		 

		img5.setBounds(860,100,400,513);

		
		add(img1);

		add(img2);

		add(img3);

		add(img4);

        add(img5);


		add(img);
		
		beef_bhuna.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
       beef_kacchi.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		chicken_roast.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
       morog_polao.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});


		 search.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){

					String searchText= t1.getText().toLowerCase();

					boolean a=beef_kacchi.getText().toLowerCase().contains(searchText);

					beef_kacchi.setVisible(a);

					img1.setVisible(a);	

				}

		});

		search.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){

					String searchText= t1.getText().toLowerCase();

					boolean b=beef_bhuna.getText().toLowerCase().contains(searchText);

					beef_bhuna.setVisible(b);

					img2.setVisible(b);	

				}

		});

        search.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){

					String searchText= t1.getText().toLowerCase();

					boolean c=chicken_roast.getText().toLowerCase().contains(searchText);

					chicken_roast.setVisible(c);

					img3.setVisible(c);	

				}

		});

		search.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){

					String searchText= t1.getText().toLowerCase();

					boolean d=morog_polao.getText().toLowerCase().contains(searchText);

					morog_polao.setVisible(d);

					img4.setVisible(d);	

				}

		});


		back.addActionListener(new ActionListener(){

			public void actionPerformed(ActionEvent e){

		     dinner dnr = new dinner();
             dnr.setVisible(true);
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
 
	   dinner2 dnr = new dinner2();


	}

}
 