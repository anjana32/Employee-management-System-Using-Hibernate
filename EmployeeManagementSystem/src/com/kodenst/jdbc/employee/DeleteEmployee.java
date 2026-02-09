package com.kodenst.jdbc.employee;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class DeleteEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteEmployee frame = new DeleteEmployee();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public DeleteEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 206, 235));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("DELETE AN EMPLOYEE");
		lblNewLabel.setBounds(130, 11, 176, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("EMPLOYEE ID");
		lblNewLabel_1.setBounds(44, 49, 96, 14);
		contentPane.add(lblNewLabel_1);
		
		id = new JTextField();
		id.setBounds(252, 46, 96, 20);
		contentPane.add(id);
		id.setColumns(10);
		
		JButton deletebtn = new JButton("DELETE");
		deletebtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Connection con = null;
				 PreparedStatement  ps = null;
				 Scanner sc = new Scanner(System.in);
				 String dpath = "com.mysql.cj.jdbc.Driver";
				 String url = "jdbc:mysql://localhost:3306/rest?user=root&password=root";
				 String sql = "delete from employee where id=?";
				 
				 try {
					 Class.forName(dpath);
					 con= DriverManager.getConnection(url);
					 ps=con.prepareStatement(sql);
					
					 int id1 =  Integer.parseInt(id.getText());
					
					 ps.setInt(1, id1);
					 
					 
					 int rows = ps.executeUpdate();

					    if (rows > 0) {
					        JOptionPane.showMessageDialog(
					            null,
					            rows + " Employee Deleted SuccessFully!",
					            "Success",
					            JOptionPane.INFORMATION_MESSAGE
					        );
					    }
					 
					 
				 }catch(Exception e2) {
					 e2.printStackTrace();
				 }
				 
				 finally {
						try {
							if(con!=null) con.close();
							if(ps!=null) ps.close();
							 if(sc!=null) sc.close();
						} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
					 
					 
				 }
			}
		});
		deletebtn.setBounds(154, 108, 88, 22);
		contentPane.add(deletebtn);
		
		JButton back = new JButton("BACK");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e3) {
				back.addActionListener(e1 -> {
				    new Index();
				    dispose();
				});
			}
		});
		back.setBounds(309, 203, 88, 22);
		contentPane.add(back);
		setVisible(true);
	}

}
