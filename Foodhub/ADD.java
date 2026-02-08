import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;






public class ADD extends JFrame {

    JTextField jt1,jt2;
    JButton bt1,bt2,bt3,home;
    JScrollPane js1;
    JTable t1;
    DefaultTableModel m;
    


    ADD(){

        t1 = new JTable();

        Object[] columns = {"Item","Quantity"};
        
        DefaultTableModel m = new DefaultTableModel();
        m.setColumnIdentifiers(columns);
        t1.setModel(m);
        
       
        t1.setBackground(Color.gray);
        t1.setForeground(Color.blue);                                                  
        t1.setRowHeight(40);                                                                             
        t1.setFont(new Font("Arial",Font.BOLD,14));
        


        jt1 = new JTextField();
        jt2 = new JTextField();

        bt1 = new JButton("Add");
        bt2 = new JButton("Update");
        bt3 = new JButton("Delete");
		home=new JButton("Home");

        


        jt1.setBounds(80,250,200,30);
        jt2.setBounds(80,280,200,30);


        bt1.setBounds(350,200,100,30);
        bt2.setBounds(350,250,100,30);
        bt3.setBounds(350,300,100,30);
		home.setBounds(460,250,120,40);
    

        js1 = new JScrollPane(t1);
        js1.setBounds(0,0,800,180);
        

        Object[] row = new Object[2];
        bt1.addActionListener(new ActionListener() {

            
            public void actionPerformed(ActionEvent  e){
                row [0] = jt1.getText();
                row [1] = jt2.getText();
                m.addRow(row);


            }
        });

        bt2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                int i =  t1.getSelectedRow();
                if(i>=0){
                    m.setValueAt(jt1.getText(),i,0);
                    m.setValueAt(jt2.getText(),i,1);

                }
                else{System.out.println("Error");}
            }

        });
        
        bt3.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                int i = t1.getSelectedRow();

                if(i>=0){
                    m.removeRow(i);
                }
                else{
                    System.out.println("Error");
                }
            }
        });
		
	    home.addActionListener(new ActionListener(){

			public void actionPerformed(ActionEvent e){

			Home homepage =new Home();

			homepage.setVisible(true);

		    dispose();

			}

			});






         
        // home.setBackground(Color.RED);
        setTitle("ADD");
        setSize(800,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
        add(jt1);
        add(jt2);
        add(bt1);
        add(bt2);
        add(bt3);
        add(js1);
        add(t1);
		add(home);
       
       

       
        





    }

    
    



    public static void main (String[] args){
        new ADD();
    }
    
}

