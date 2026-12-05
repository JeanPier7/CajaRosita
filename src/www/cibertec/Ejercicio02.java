package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;
import java.awt.Window.Type;

public class Ejercicio02 {

	private JFrame frmLibreria;
	private JLabel lblNewLabel;
	private JLabel lblCantidad;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio02 window = new Ejercicio02();
					window.frmLibreria.setVisible(true);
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
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLibreria = new JFrame();
		frmLibreria.setTitle("Libreria");
		frmLibreria.setBounds(100, 100, 450, 300);
		frmLibreria.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibreria.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Marca");
		lblNewLabel.setBounds(10, 11, 60, 14);
		frmLibreria.getContentPane().add(lblNewLabel);
		
		lblCantidad = new JLabel("Cantidad");
		lblCantidad.setBounds(10, 34, 60, 14);
		frmLibreria.getContentPane().add(lblCantidad);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Standford", "Alpha", "Justus", "Loro"}));
		comboBox.setBounds(106, 7, 96, 22);
		frmLibreria.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(106, 31, 96, 20);
		frmLibreria.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(338, 7, 88, 22);
		frmLibreria.getContentPane().add(btnNewButton);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.setBounds(338, 30, 88, 22);
		frmLibreria.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 59, 416, 193);
		frmLibreria.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}

}
