package view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;

public class view_form extends JFrame {
	public JTextField txt_nombre;
	public JTextField txt_id;
	public JTextField txt_email;
	public JButton btn_limpiar;
	public JButton btn_ok;
	public JButton btn_cancel;
	public JButton btn_buscar;
	public JButton btn_eliminar;

	public view_form() {
		setTitle("REGISTRO");
		getContentPane().setLayout(null);

		setBounds(100, 100, 364, 260);
		
		JLabel lblNewLabel = new JLabel("NOMBRE");
		lblNewLabel.setBounds(29, 26, 70, 12);
		getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("CEDULA");
		lblNewLabel_1.setBounds(29, 57, 70, 12);
		getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("EMAIL");
		lblNewLabel_2.setBounds(29, 90, 70, 12);
		getContentPane().add(lblNewLabel_2);
		
		btn_ok = new JButton("OK");
		btn_ok.setEnabled(false);
		btn_ok.setBounds(123, 132, 84, 20);
		getContentPane().add(btn_ok);
		
		txt_nombre = new JTextField();
		txt_nombre.setBounds(123, 23, 199, 18);
		getContentPane().add(txt_nombre);
		txt_nombre.setColumns(10);
		
		txt_id = new JTextField();
		txt_id.setBounds(123, 54, 199, 18);
		getContentPane().add(txt_id);
		txt_id.setColumns(10);
		
		txt_email = new JTextField();
		txt_email.setBounds(123, 87, 199, 18);
		getContentPane().add(txt_email);
		txt_email.setColumns(10);
		
		btn_limpiar = new JButton("LIMPIAR");
		btn_limpiar.setBounds(15, 132, 98, 20);
		getContentPane().add(btn_limpiar);
		
		btn_cancel = new JButton("CANCELAR");
		btn_cancel.setBounds(217, 132, 105, 20);
		getContentPane().add(btn_cancel);
		
		btn_buscar = new JButton("BUSCAR");
		btn_buscar.setBounds(15, 165, 150, 20);
		getContentPane().add(btn_buscar);
		
		btn_eliminar = new JButton("ELIMINAR");
		btn_eliminar.setBounds(172, 165, 150, 20);
		getContentPane().add(btn_eliminar);
		
		new controller.logic_view_form(this);
	}
}
