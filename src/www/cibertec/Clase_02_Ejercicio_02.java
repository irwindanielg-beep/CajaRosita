package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Clase_02_Ejercicio_02 implements ActionListener {

	private JFrame frmTramos;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JTextArea textArea;
	private JTextField txtPrice;
	private JTextField txtQty;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Clase_02_Ejercicio_02 window = new Clase_02_Ejercicio_02();
					window.frmTramos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Clase_02_Ejercicio_02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTramos = new JFrame();
		frmTramos.setTitle("TRAMOS");
		frmTramos.setBounds(100, 100, 450, 300);
		frmTramos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTramos.getContentPane().setLayout(null);
		
		btnNewButton = new JButton("PROCESAR");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(295, 10, 120, 20);
		frmTramos.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("BORRAR");
		btnNewButton_1.setBounds(294, 40, 121, 20);
		frmTramos.getContentPane().add(btnNewButton_1);
		
		lblNewLabel = new JLabel("New label");
		lblNewLabel.setBounds(38, 44, 36, -21);
		frmTramos.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("PRECIO");
		lblNewLabel_1.setBounds(30, 14, 68, 12);
		frmTramos.getContentPane().add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("CANTIDAD");
		lblNewLabel_2.setBounds(30, 44, 68, 16);
		frmTramos.getContentPane().add(lblNewLabel_2);
		
		textArea = new JTextArea();
		textArea.setBounds(10, 70, 416, 183);
		frmTramos.getContentPane().add(textArea);
		
		txtPrice = new JTextField();
		txtPrice.setBounds(108, 11, 96, 18);
		frmTramos.getContentPane().add(txtPrice);
		txtPrice.setColumns(10);
		
		txtQty = new JTextField();
		txtQty.setBounds(108, 41, 96, 18);
		frmTramos.getContentPane().add(txtQty);
		txtQty.setColumns(10);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		
		//DECLARACION VARIABLE
		double precio;
		int	cantidad;
		
		//ENTRADA DATOS
		
		
		//PROCESO DATOS
		
		
		//SALIDA DATOS
	}
}
