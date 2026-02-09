package com.kodenst.jdbc.employee;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;

public class UpdateEmployee extends JFrame {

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
					UpdateEmployee frame = new UpdateEmployee();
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
	public UpdateEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 206, 235));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("UPDATE EMPLOYEE DETAILS");
		lblNewLabel.setBounds(136, 11, 180, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ENTER ID");
		lblNewLabel_1.setBounds(102, 59, 72, 14);
		contentPane.add(lblNewLabel_1);
		
		id = new JTextField();
		id.setBounds(241, 56, 96, 20);
		contentPane.add(id);
		id.setColumns(10);
		
		JLabel Lname = new JLabel("NEW NAME");
		Lname.setBackground(new Color(135, 206, 235));
		Lname.setBounds(21, 106, 96, 14);
		contentPane.add(Lname);
		
		JLabel Lgender = new JLabel("NEW GENDER");
		Lgender.setBounds(21, 152, 88, 14);
		contentPane.add(Lgender);
		
		JLabel Lalary = new JLabel("NEW SALARY");
		Lalary.setBounds(21, 198, 96, 14);
		contentPane.add(Lalary);
		
		name = new JTextField();
		name.setBounds(148, 103, 96, 20);
		contentPane.add(name);
		name.setColumns(10);
		
		gender = new JTextField();
		gender.setBounds(148, 149, 96, 20);
		contentPane.add(gender);
		gender.setColumns(10);
		
		salary = new JTextField();
		salary.setBounds(148, 195, 96, 20);
		contentPane.add(salary);
		salary.setColumns(10);
		
		JButton updatename = new JButton("UPDATE NAME");
		updatename.setBounds(271, 102, 132, 22);
		contentPane.add(updatename);
		
		JButton updateGender = new JButton("UPDATE GENDER");
		updateGender.setBounds(271, 148, 132, 22);
		contentPane.add(updateGender);
		
		JButton updateSalary = new JButton("UPDATE SALARY");
		updateSalary.setBounds(271, 194, 132, 22);
		contentPane.add(updateSalary);
		
		
		// Disable buttons initially
        updatename.setEnabled(false);
        updateGender.setEnabled(false);
        updateSalary.setEnabled(false);
        
        JButton back = new JButton("BACK");
        back.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		back.addActionListener(e1 -> {
				    new Index();
				    dispose();
				});
        	}
        });
        back.setBounds(315, 241, 88, 22);
        contentPane.add(back);
        
        
        // Enable UPDATE NAME only if name is typed
        name.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updatename.setEnabled(!name.getText().trim().isEmpty());
            }
            public void removeUpdate(DocumentEvent e) {
                updatename.setEnabled(!name.getText().trim().isEmpty());
            }
            public void changedUpdate(DocumentEvent e) {
                updatename.setEnabled(!name.getText().trim().isEmpty());
            }
        });
        
        
        // Enable UPDATE GENDER only if gender is typed
        gender.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateGender.setEnabled(!gender.getText().trim().isEmpty());
            }
            public void removeUpdate(DocumentEvent e) {
                updateGender.setEnabled(!gender.getText().trim().isEmpty());
            }
            public void changedUpdate(DocumentEvent e) {
                updateGender.setEnabled(!gender.getText().trim().isEmpty());
            }
        });
        
        
     // Enable UPDATE SALARY only if salary is typed
        salary.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateSalary.setEnabled(!salary.getText().trim().isEmpty());
            }
            public void removeUpdate(DocumentEvent e) {
                updateSalary.setEnabled(!salary.getText().trim().isEmpty());
            }
            public void changedUpdate(DocumentEvent e) {
                updateSalary.setEnabled(!salary.getText().trim().isEmpty());
            }
        });
        
        updatename.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateColumn("name", name.getText());
            }
        });

        updateGender.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateColumn("gender", gender.getText());
            }
        });

        updateSalary.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateColumn("salary", salary.getText());
            }
        });
    }

    // JDBC Update Logic
    private void updateColumn(String column, String value) {

        if (id.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/rest", "root", "root");

            String sql = "UPDATE employee SET " + column + " = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, value);
            ps.setInt(2, Integer.parseInt(id.getText()));

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, column + " updated successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Employee ID not found");
            }

            ps.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
   // setVisible(true);

}	


