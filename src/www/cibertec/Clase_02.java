package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.JLabel;

public class Clase_02 implements ActionListener {

	private JFrame frame;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Clase_02 window = new Clase_02();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Clase_02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		btnNewButton = new JButton("PROCESAR");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(300, 10, 109, 20);
		frame.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("BORRAR");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(300, 41, 109, 20);
		frame.getContentPane().add(btnNewButton_1);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(92, 10, 96, 18);
		frame.getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(92, 41, 96, 18);
		frame.getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		lblNewLabel = new JLabel("Precio");
		lblNewLabel.setBounds(23, 14, 59, 12);
		frame.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(23, 45, 59, 12);
		frame.getContentPane().add(lblNewLabel_1);
		
		textArea = new JTextArea();
		textArea.setBounds(10, 69, 416, 158);
		frame.getContentPane().add(textArea);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_1) {
			do_btnNewButton_1_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected  void do_btnNewButton_actionPerformed(ActionEvent e) {
	
	//ENTRADA VARIABLES
		double precio, importeCompra, importeDescuento, importePagar;
		int cantidad;
	
	// ENTRADA DE DATOS
		precio = Double.parseDouble(txtPrecio.getText());
		cantidad = Integer.parseInt(txtCantidad.getText());
			
	// PROCESO CALCULO
		importeCompra = precio * cantidad;
	
		if (cantidad > 12 ) {
			importeDescuento = importeCompra * 0.10;
		} else {
			importeDescuento = 0;
		}
		importePagar = importeCompra - importeDescuento;
		//Fin
	//SALIDA
	
		textArea.setText("SALIDA DE RESULTADOS \n\n");
		textArea.append("Importe de Compra : " + importeCompra + "\n");
		textArea.append("Importe de Descuento : " + importeDescuento + "\n");
		textArea.append("Importe a Pagar : " + importePagar);
	}
	
	protected void do_btnNewButton_1_actionPerformed(ActionEvent e) {
		txtPrecio.setText("");
		txtCantidad.setText("");
		textArea.setText("");
		txtPrecio.requestFocus();
	}
}
