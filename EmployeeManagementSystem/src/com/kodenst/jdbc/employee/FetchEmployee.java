package com.kodenst.jdbc.employee;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class FetchEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;
	private JTextArea textArea;
	private JButton back;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FetchEmployee frame = new FetchEmployee();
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
	public FetchEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 206, 235));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("FETCH AN EMPLOYEE DETAILS");
		lblNewLabel.setBounds(113, 23, 239, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ENTER ID");
		lblNewLabel_1.setBounds(61, 48, 105, 14);
		contentPane.add(lblNewLabel_1);
		
		id = new JTextField();
		id.setBounds(238, 45, 96, 20);
		contentPane.add(id);
		id.setColumns(10);
		
		
		
		JButton btnFetch = new JButton("FETCH");
		btnFetch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int id1 = Integer.parseInt(id.getText());	
				
				try {
					
					// 1. Load Driver
					Class.forName("com.mysql.cj.jdbc.Driver");
					
					// 2. Get connection 
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rest", "root", "root");
					
					// 3. Prepare SQL
					
					String sql = "SELECT * FROM employee where id =?";
					PreparedStatement ps = con.prepareStatement(sql);
					ps.setInt(1, id1);
					
					// 4. Execute query
                    ResultSet rs = ps.executeQuery();
                    
                    // 5. Display result 
                    
                    if (rs.next()) {
                    	textArea.setText(
                    			"Employee ID: "+ rs.getInt("id") + "\n" +
                    			"Name : " + rs.getString("name") + "\n" +
                    			"Gender : " + rs.getString("gender") + "\n" +
                    			"Salary : " + rs.getDouble("salary") 
                    			
                    			);
                    } else {
                        textArea.setText("No employee found with ID " + id);
                    }

				} catch(Exception ex) {
					ex.printStackTrace();
		            textArea.setText("Error fetching data");
					
				}
			}
		});
		btnFetch.setBounds(135, 73, 88, 22);
		contentPane.add(btnFetch);
		
		textArea = new JTextArea();
		textArea.setBounds(35, 107, 330, 97);
		contentPane.add(textArea);
		
		back = new JButton("BACK");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				back.addActionListener(e1 -> {
				    new Index();
				    dispose();
				});
			}
		});
		back.setBounds(324, 230, 88, 22);
		contentPane.add(back);
		
		setVisible(true);

	}
}
