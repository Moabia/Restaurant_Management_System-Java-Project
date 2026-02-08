import javax.swing.*;

import java.awt.*;

import java.awt.event.*;
 
public class dinner extends JFrame{

	    private JTextField t1;

		private JLabel img,img1,img2,img3,img4,img5;

		private JButton plain_rice,fried_rice,chicken_khichuri,bhorta_khichuri,back,home,search,next;

		private ImageIcon image,image1,image2,image3,image4,image5;

		private Font f3,f1,f2;

		//private ImageIcon icon;//

	dinner(){
 
		t1=new JTextField();

		plain_rice =new JButton("Plain Rice");

		fried_rice=new JButton("Fried Rice");

		chicken_khichuri=new JButton("Chicken Khichuri");

		bhorta_khichuri= new JButton("Bhorta Khichuri");

		back=new JButton("Back");

		home=new JButton("Home");

		search= new JButton("Search");
        next=new JButton("next");
		t1.setBounds(480,30,150,30);

		plain_rice.setBounds(90,300,220,40);

		fried_rice.setBounds(90,590,220,40);

		chicken_khichuri.setBounds(540,300,220,40);

		bhorta_khichuri.setBounds(540,590,220,40);

		back.setBounds(1200,30,100,30);

		home.setBounds(80,38,100,30);

		search.setBounds(650,30,100,30);
		next.setBounds(1000,620,140,40);

		f1 =  new Font("Ariel",Font.BOLD,14);

		f2 =  new Font("Ariel",Font.BOLD,20);

	    f3 =  new Font("Ariel",Font.BOLD,18);

		t1.setFont(f2);

		plain_rice.setFont(f2);

		fried_rice.setFont(f3);

		chicken_khichuri.setFont(f2);

		bhorta_khichuri.setFont(f3);

		back.setFont(f2);

		home.setFont(f2);

		search.setFont(f2);
		next.setFont(f2);

		home.setForeground(Color.WHITE);

		plain_rice.setBackground(Color.WHITE);

		fried_rice.setBackground(Color.WHITE);

		chicken_khichuri.setBackground(Color.WHITE);

		bhorta_khichuri.setBackground(Color.WHITE);

		back.setBackground(Color.YELLOW);

		home.setBackground(Color.BLACK);

		search.setBackground(Color.ORANGE);
		next.setBackground(Color.YELLOW);

		add(t1);

		add(plain_rice);

		add(fried_rice);

		add(chicken_khichuri);

		add(bhorta_khichuri);

		add(back);

		add(home);

		add(search);
		add(next);

		image=new ImageIcon("D:\\project\\Foodhub\\photos\\main.jpg");

		img=new JLabel(image);

		img.setBounds(0,0,1350,720);

		image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\plain_rice.jpg");

		img1 =new JLabel(image1);		 

		img1.setBounds(60,100,270,180);

		image2 = new ImageIcon("D:\\project\\Foodhub\\photos\\fried_rice.jpg");

		img2 =new JLabel(image2);		 

		img2.setBounds(60,390,270,180);

		image3 = new ImageIcon("D:\\project\\Foodhub\\photos\\chicken_khichuri.jpg");

		img3 =new JLabel(image3);		 

		img3.setBounds(510,100,270,180);

		image4 = new ImageIcon("D:\\project\\Foodhub\\photos\\bhorta_khichuri.jpg");

		img4 =new JLabel(image4);		 

        img4.setBounds(510,390,270,180);
		
		image5 = new ImageIcon("D:\\project\\Foodhub\\photos\\menu1.jpg");

		img5 =new JLabel(image5);		 

		img5.setBounds(860,100,400,513);

		
		add(img1);

		add(img2);

		add(img3);

		add(img4);

		add(img5);


		add(img);


		 search.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){

					String searchText= t1.getText().toLowerCase();

					boolean a=plain_rice.getText().toLowerCase().contains(searchText);

					plain_rice.setVisible(a);

					img1.setVisible(a);	

				}

		});

		search.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){

					String searchText= t1.getText().toLowerCase();

					boolean b=fried_rice.getText().toLowerCase().contains(searchText);

					fried_rice.setVisible(b);

					img2.setVisible(b);	

				}

		});

        search.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){

					String searchText= t1.getText().toLowerCase();

					boolean c=chicken_khichuri.getText().toLowerCase().contains(searchText);

					chicken_khichuri.setVisible(c);

					img3.setVisible(c);	

				}

		});

		search.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){

					String searchText= t1.getText().toLowerCase();

					boolean d=bhorta_khichuri.getText().toLowerCase().contains(searchText);

					bhorta_khichuri.setVisible(d);

					img4.setVisible(d);	

				}

		});
		plain_rice.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
       fried_rice.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		chicken_khichuri.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
				}
		});
		 bhorta_khichuri.addActionListener(new ActionListener(){ 
				public void actionPerformed(ActionEvent ae){
					
					Confirm cnfrm =new Confirm();
					cnfrm.setVisible(true);
					dispose();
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
			
		 next.addActionListener(new ActionListener(){ 

				public void actionPerformed(ActionEvent ae){
                 
				  dinner2 dnr = new dinner2();
				  dnr.setVisible(true);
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
 
	   dinner dnr = new dinner();


	}

}
 