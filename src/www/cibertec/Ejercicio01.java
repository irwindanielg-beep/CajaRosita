package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

public class Ejercicio01 implements ActionListener {

	private JFrame frmMochilaByDaniel;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.frmMochilaByDaniel.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame..
	 * Holamundo
	 */
	private void initialize() {
		frmMochilaByDaniel = new JFrame();
		frmMochilaByDaniel.setFont(new Font("Dialog", Font.PLAIN, 10));
		frmMochilaByDaniel.setTitle("Mochila by Daniel García");
		frmMochilaByDaniel.setBounds(100, 100, 444, 302);
		frmMochilaByDaniel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochilaByDaniel.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel.setBounds(10, 10, 44, 12);
		frmMochilaByDaniel.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1.setBounds(10, 45, 59, 12);
		frmMochilaByDaniel.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Sherman", "Faguo", "Aldo", "Suburban"}));
		comboBox.setBounds(73, 7, 108, 20);
		frmMochilaByDaniel.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(73, 43, 108, 18);
		frmMochilaByDaniel.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.addActionListener(this);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnNewButton.setBounds(299, 7, 84, 20);
		frmMochilaByDaniel.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Borrar");
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnNewButton_1.setBounds(299, 42, 84, 20);
		frmMochilaByDaniel.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 78, 416, 175);
		frmMochilaByDaniel.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected static void do_btnNewButton_actionPerformed(ActionEvent e) {
	}
}
