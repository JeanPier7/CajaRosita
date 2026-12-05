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

public class Ejercicio01 {

	private JFrame frmMochila;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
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
					Ejercicio01 window = new Ejercicio01();
					window.frmMochila.setVisible(true);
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
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmMochila = new JFrame();
		frmMochila.setTitle("Mochila by Jean Pierre Perez Chamorro");
		frmMochila.setBounds(100, 100, 450, 300);
		frmMochila.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochila.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(10, 11, 60, 14);
		frmMochila.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 36, 60, 14);
		frmMochila.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Sherman ", "Faguo ", "Aldo ", "Suburban", ""}));
		comboBox.setBounds(105, 7, 96, 22);
		frmMochila.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(105, 33, 96, 20);
		frmMochila.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(338, 7, 88, 22);
		frmMochila.getContentPane().add(btnNewButton);
		
		btnBorrar = new JButton("Limpiar");
		btnBorrar.setBounds(338, 32, 88, 22);
		frmMochila.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 61, 416, 191);
		frmMochila.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
}
