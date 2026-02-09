package com.kodenst.jdbc.employee;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextArea;

import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

public class FetchAllEmployees extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FetchAllEmployees frame = new FetchAllEmployees();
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
	public FetchAllEmployees() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 206, 235));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("FETCH ALL EMPLOYEES");
		lblNewLabel.setBounds(108, 11, 179, 14);
		getContentPane().add(lblNewLabel);
		
		JButton fetchbtn = new JButton("FETCH");
		fetchbtn.setBounds(141, 36, 88, 22);
		getContentPane().add(fetchbtn);
		
		table = new JTable(); // initialize table
		JScrollPane scrollPane = new JScrollPane(table); // wrap the table inside a scroll pane
		scrollPane.setBounds(50, 69, 295, 183); // set position and size
		contentPane.add(scrollPane); // add the scroll pane to the panel
		
		
		fetchbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            Connection con = DriverManager.getConnection(
		                    "jdbc:mysql://localhost:3306/rest", "root", "root");

		            String sql = "SELECT * FROM employee";
		            Statement stmt = con.createStatement();
		            ResultSet rs = stmt.executeQuery(sql);
		            
		   


		            // Table model with column names
		            DefaultTableModel model = new DefaultTableModel(
		                    new Object[]{"ID", "Name", "Gender", "Salary"}, 0);

		            while (rs.next()) {
		                Object[] row = new Object[]{
		                        rs.getInt("id"),
		                        rs.getString("name"),
		                        rs.getString("gender"),
		                        rs.getDouble("salary")
		                };
		                model.addRow(row);
		            }

		            table.setModel(model);

		            // Alternating row colors
		            table.setDefaultRenderer(Object.class, (TableCellRenderer) new DefaultTableCellRenderer() {
		                @Override
		                public java.awt.Component getTableCellRendererComponent(JTable table, Object value,
		                        boolean isSelected, boolean hasFocus, int row, int column) {

		                    super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

		                    if (row % 2 == 0) {
		                        setBackground(Color.WHITE);
		                        setForeground(Color.BLACK);
		                    } else {
		                        setBackground(Color.BLACK);
		                        setForeground(Color.WHITE);
		                    }
		                    return this;
		                }
		            });
		            
		            table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
		            table.getTableHeader().setBackground(Color.LIGHT_GRAY);
		            table.getTableHeader().setForeground(Color.BLUE);

		        } catch (Exception ex) {
		            ex.printStackTrace();
		        }
			}
		});
		
		fetchbtn.setBounds(137, 36, 88, 22);
		contentPane.add(fetchbtn);
		
		table = new JTable();
		table.setBounds(50, 69, 295, 183);
		contentPane.add(table);
		
		JButton back = new JButton("BACK");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				back.addActionListener(e1 -> {
				    new Index();
				    dispose();
			
		});
		}
		});
		back.setBounds(416, 285, 88, 22);
		contentPane.add(back);
		
		setVisible(true);
	
	}
}


