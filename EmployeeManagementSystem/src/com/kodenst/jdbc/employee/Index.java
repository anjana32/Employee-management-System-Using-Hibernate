package com.kodenst.jdbc.employee;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Index extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Index frame = new Index();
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
	public Index() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 206, 235));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
		lblNewLabel.setBounds(118, 22, 232, 14);
		contentPane.add(lblNewLabel);
		
		JButton fetchemp = new JButton("FETCH EMPLOYEE");
		fetchemp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new FetchEmployee();
				dispose();
			}
		});
		fetchemp.setBounds(10, 95, 184, 22);
		contentPane.add(fetchemp);
		
		JButton addemp = new JButton("ADD EMPLOYEE");
		addemp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				    new AddEmployee();
				    dispose();
			}
				
		});
		addemp.setBounds(10, 153, 184, 22);
		contentPane.add(addemp);
		
		JButton fetchallemp = new JButton("FETCH ALL EMPLOYEES");
		fetchallemp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				    new FetchAllEmployees();
				    dispose();
				
			}
		});
		fetchallemp.setBounds(239, 95, 187, 22);
		contentPane.add(fetchallemp);
		
		JButton delemp = new JButton("DELETE EMPLOYEE");
		delemp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new DeleteEmployee();
				dispose();
			}
		});
		delemp.setBounds(239, 153, 187, 22);
		contentPane.add(delemp);
		
		JButton updateemp = new JButton("UPDATE EMPLOYEE");
		updateemp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UpdateEmployee ue = new UpdateEmployee();
				ue.setVisible(true);
				dispose();
			}
		});
		updateemp.setBounds(159, 209, 191, 22);
		contentPane.add(updateemp);
		
		 setVisible(true);

	}	

}

