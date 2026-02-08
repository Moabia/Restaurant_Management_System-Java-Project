import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class BREAKFAST extends JFrame implements ActionListener{

    JLabel l1,l2,l5,l6,l7,l8,l9,l10,l11,l12;
    JButton b1,b2,back;
    ImageIcon image1,image2,image3,image4,image5,image6;
    JPanel p1,p2,p3;
    



    BREAKFAST(){

        image1 = new ImageIcon("D:\\project\\Foodhub\\photos\\egg.png");
                
        l1 = new JLabel();
        l1.setText("Egg");
        l1.setText("Egg");
        l1.setIcon(image1);
        l1.setHorizontalTextPosition(JLabel.CENTER);
        l1.setVerticalTextPosition(JLabel.BOTTOM);
        l1.setBounds(200,130,250,500);
        l1.setFont(new Font("MV Boli",Font.PLAIN,20));
        l1.setOpaque(true);


        image2 = new ImageIcon("D:\\project\\Foodhub\\photos\\khichuri.png");
        l2 = new JLabel();
        l2.setText("Khichuri");
        l2.setIcon(image2);
        l2.setHorizontalTextPosition(JLabel.CENTER);
        l2.setVerticalTextPosition(JLabel.BOTTOM);
        l2.setBounds(450,100,200,300);
        l2.setFont(new Font("MV Boli",Font.PLAIN,20));
        l2.setIconTextGap(10);


        image5 = new ImageIcon("D:\\project\\Foodhub\\photos\\srma.png");
        l5 = new JLabel();
        l5.setText("Shwarma");
        l5.setIcon(image5);
        l5.setHorizontalTextPosition(JLabel.CENTER);
        l5.setVerticalTextPosition(JLabel.BOTTOM);
        l5.setBounds(450,380,200,290);
        l5.setFont(new Font("MV Boli",Font.PLAIN,20));

        image6 = new ImageIcon("D:\\project\\Foodhub\\photos\\chkn.png");
        l6 = new JLabel();
        l6.setText("Chicken");
        l6.setIcon(image6);
        l6.setHorizontalTextPosition(JLabel.CENTER);
        l6.setVerticalTextPosition(JLabel.BOTTOM);
        l6.setBounds(700,190,200,400);
        l6.setFont(new Font("MV Boli",Font.PLAIN,20));


        l8 = new JLabel();
        l8.setText("Price");
        l8.setBounds(100,1,430,60);
        l8.setFont(new Font("Verdana",Font.PLAIN,30));

        l9 = new JLabel();
        l9.setText("Egg : 25 Taka");
        l9.setFont(new Font("Verdana",Font.PLAIN,20));
        l9.setBounds(50,50,430,60);
;
        l10 = new JLabel();
        l10.setText("Khichuri : 100 Taka");
        l10.setFont(new Font("Verdana",Font.PLAIN,20));
        l10.setBounds(50,100,430,60);

        l11 = new JLabel();
        l11.setText("Chicken : 120 Taka");
        l11.setFont(new Font("Verdana",Font.PLAIN,20));
        l11.setBounds(50,150,430,60);

        l12 = new JLabel();
        l12.setText("Shwarma : 90 Taka");
        l12.setFont(new Font("Verdana",Font.PLAIN,20));
        l12.setBounds(50,200,430,60);

        

        l7 = new JLabel();
        l7.setText("Breakfast Menu");
        l7.setBounds(100,1,430,60);
        l7.setFont(new Font("Verdana",Font.PLAIN,20));


        b1 = new JButton();
        b1.setBounds(900,570,200,50);
        b1.setText("Next Page");
        b1.setForeground(Color.BLUE);
        b1.addActionListener(this);
		
		back=new JButton("Back");
		back.setBounds(900,40,120,40);


        p2 = new JPanel();
        p2 = new JPanel();
        p2.setBackground(Color.GRAY);
        p2.setBounds(890,230,300,300);
        p2.add(l8);
        p2.add(l9);
        p2.add(l10);
        p2.add(l11);
        p2.add(l12);
        

        p1 = new JPanel();
        p1.setBackground(Color.RED);
        p1.setBounds(380,10,350,50);
        p1.add(l7);


    back.setForeground(Color.BLACK);    
   back.setBackground(Color.ORANGE);


        setTitle("Breakfast Menu");
        setSize(1200,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		setLocationRelativeTo(null);
        setVisible(true);
        add(l1);
        add(l2);
        add(l5);
        add(l6);
        add(p1);
        add(p2);
        add(b1);
		add(back);
		
		
		 back.addActionListener(new ActionListener(){

			public void actionPerformed(ActionEvent e){

			Home homepage =new Home();

			homepage.setVisible(true);

		    dispose();

			}

			});


    }
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1) {
            ADD ad = new ADD();
        }
    }
    


    public static void main (String[] args){
      BREAKFAST B = new BREAKFAST();
    }
}
