package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextPane;
import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;

public class Ejercicio02 {

	private JFrame frmLibreraByDaniel;
	private JComboBox comboBox;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio02 window = new Ejercicio02();
					window.frmLibreraByDaniel.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame..
	 */
	private void initialize() {
		frmLibreraByDaniel = new JFrame();
		frmLibreraByDaniel.setTitle("Librería by Daniel García\r\n");
		frmLibreraByDaniel.setBounds(100, 100, 485, 342);
		frmLibreraByDaniel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibreraByDaniel.getContentPane().setLayout(null);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Stanford", "Justus", "Loro"}));
		comboBox.setBounds(72, 10, 111, 20);
		frmLibreraByDaniel.getContentPane().add(comboBox);
		
		lblNewLabel = new JLabel("Marca");
		lblNewLabel.setBounds(18, 14, 44, 12);
		frmLibreraByDaniel.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(18, 50, 44, 12);
		frmLibreraByDaniel.getContentPane().add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBounds(72, 47, 111, 18);
		frmLibreraByDaniel.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(351, 10, 84, 20);
		frmLibreraByDaniel.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Borrar");
		btnNewButton_1.setBounds(351, 46, 84, 20);
		frmLibreraByDaniel.getContentPane().add(btnNewButton_1);
		
		textArea = new JTextArea();
		textArea.setBounds(10, 75, 451, 220);
		frmLibreraByDaniel.getContentPane().add(textArea);
	}

}
