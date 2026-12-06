package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RetoCuybit1 implements ActionListener {

	private JFrame frmSueldo;
	private JLabel lblNewLabel;
	private JTextField textHoras;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JTextArea textSalida;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RetoCuybit1 window = new RetoCuybit1();
					window.frmSueldo.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public RetoCuybit1() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmSueldo = new JFrame();
		frmSueldo.setTitle("SUELDO");
		frmSueldo.setBounds(100, 100, 450, 300);
		frmSueldo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSueldo.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("HORAS");
		lblNewLabel.setBounds(21, 13, 44, 12);
		frmSueldo.getContentPane().add(lblNewLabel);
		
		textHoras = new JTextField();
		textHoras.setBounds(76, 10, 53, 18);
		frmSueldo.getContentPane().add(textHoras);
		textHoras.setColumns(10);
		
		btnNewButton = new JButton("PROCESAR");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(306, 10, 103, 20);
		frmSueldo.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("BORRAR");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(306, 40, 103, 20);
		frmSueldo.getContentPane().add(btnNewButton_1);
		
		textSalida = new JTextArea();
		textSalida.setBounds(10, 82, 416, 171);
		frmSueldo.getContentPane().add(textSalida);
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
		//DECLARACIÓN VARIABLES
			int cantHoras, cantHorasExtras;
			double sueldoBasico, sueldoHoraExtra, sueldoNeto;
		
		//ENTRADA DATOS
			cantHoras = Integer.parseInt(textHoras.getText());
		
		//PROCESO DATOS
		
			if ( cantHoras <= 48 ) {
				sueldoBasico = cantHoras * 15;
				sueldoHoraExtra = 0;
				sueldoNeto = sueldoBasico + sueldoHoraExtra ;
			} else {
				sueldoBasico = 48*15;
				sueldoHoraExtra = (cantHoras - 48) * 20;
				sueldoNeto = sueldoBasico + sueldoHoraExtra ;
			}
		
		//SALIDA DATOS
			textSalida.setText("CÁLCULO DE SUELDO\n\n");
			textSalida.append("SUELDO BÁSICO: " + sueldoBasico + "\n");
			textSalida.append("SUELDO HORAS EXTRAS: " + sueldoHoraExtra +"\n\n");
			textSalida.append("SUELDO NETO: " + sueldoNeto +"\n");
	}
	protected void do_btnNewButton_1_actionPerformed(ActionEvent e) {
		
			textHoras.setText("");
			textSalida.setText("");
			textHoras.requestFocus();
	}
}
