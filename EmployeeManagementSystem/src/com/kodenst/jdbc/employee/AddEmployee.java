package com.kodenst.jdbc.employee;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class AddEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;
	private JTextField name;
	private JTextField gender;
	private JTextField salary;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddEmployee frame = new AddEmployee();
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
	public AddEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 206, 235));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("ADD EMPLOYEE");
		lblNewLabel.setBounds(173, 11, 94, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ENTER ID");
		lblNewLabel_1.setBounds(34, 53, 94, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("ENTER NAME");
		lblNewLabel_2.setBounds(34, 91, 108, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("ENTER GENDER");
		lblNewLabel_3.setBounds(34, 130, 126, 14);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("ENTER SALARY");
		lblNewLabel_4.setBounds(34, 168, 108, 14);
		contentPane.add(lblNewLabel_4);
		
		id = new JTextField();
		id.setBounds(186, 50, 96, 20);
		contentPane.add(id);
		id.setColumns(10);
		
		name = new JTextField();
		name.setBounds(186, 88, 96, 20);
		contentPane.add(name);
		name.setColumns(10);
		
		gender = new JTextField();
		gender.setBounds(186, 127, 96, 20);
		contentPane.add(gender);
		gender.setColumns(10);
		
		salary = new JTextField();
		salary.setBounds(186, 165, 96, 20);
		contentPane.add(salary);
		salary.setColumns(10);
		
		JButton addbutton = new JButton("ADD DATA");
		addbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int inid = Integer.parseInt(id.getText());
				String inname = name.getText();
				String ingender = gender.getText();
				int insalary = Integer.parseInt(salary.getText());
				
				
				// JDBC STEPS
				try {
				    Class.forName("com.mysql.cj.jdbc.Driver");
				    Connection con = DriverManager.getConnection(
				        "jdbc:mysql://localhost:3306/rest",
				        "root",
				        "root"
				    );

				    String sql = "INSERT INTO employee(id, name, gender, salary) VALUES (?, ?, ?, ?)";
				    PreparedStatement pst = con.prepareStatement(sql);

				    pst.setInt(1, inid);
				    pst.setString(2, inname);
				    pst.setString(3, ingender);
				    pst.setInt(4, insalary);

				    int rows = pst.executeUpdate();

				    if (rows > 0) {
				        JOptionPane.showMessageDialog(
				            null,
				            rows + " Employee Added SuccessFully!",
				            "Success",
				            JOptionPane.INFORMATION_MESSAGE
				        );
				    }

				    con.close();

				} catch (Exception e1) {
				    JOptionPane.showMessageDialog(
				        null,
				        e1.getMessage(),
				        "Error",
				        JOptionPane.ERROR_MESSAGE
				    );
				}

			}
		});
		addbutton.setBounds(114, 196, 108, 20);
		contentPane.add(addbutton);
		
		JButton back = new JButton("BACK");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				back.addActionListener(e1 -> {
				    new Index();
				    dispose();
				});

			}
		});
		back.setBounds(338, 230, 88, 22);
		contentPane.add(back);
		
		setVisible(true);

	}
}
