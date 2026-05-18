package controller;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import model.persona;
import model.personaDAO;
import view.view_form;

public class logic_view_form implements validable, ActionListener, DocumentListener, FocusListener {
	private view_form vf;
	private personaDAO pdao;

	public logic_view_form(view_form vf) {
		super();
		this.vf = vf;
		this.vf.btn_cancel.addActionListener(this);
		this.vf.btn_limpiar.addActionListener(this);
		this.vf.btn_ok.addActionListener(this);
		this.vf.txt_nombre.addFocusListener(this);
		this.vf.txt_id.addFocusListener(this);
		this.vf.txt_email.addFocusListener(this);
		this.vf.txt_nombre.getDocument().addDocumentListener(this);
		this.vf.txt_id.getDocument().addDocumentListener(this);
		this.vf.txt_email.getDocument().addDocumentListener(this);
		this.vf.btn_buscar.addActionListener(this);
		this.vf.btn_eliminar.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vf.btn_cancel) {
			System.exit(0);
		} else if (e.getSource() == vf.btn_limpiar) {
			limpiarCampos();
		} else if (e.getSource() == vf.btn_ok) {
			save(vf.txt_nombre.getText(), vf.txt_email.getText(), vf.txt_id.getText());
		} else if (e.getSource() == vf.btn_buscar) {
			buscarPersona();
		} else if (e.getSource() == vf.btn_eliminar) {
			eliminarPersona();
		}
	}

	private void limpiarCampos() {
		vf.txt_nombre.setText("");
		vf.txt_id.setText("");
		vf.txt_email.setText("");
		vf.txt_nombre.setBackground(Color.white);
		vf.txt_id.setBackground(Color.white);
		vf.txt_email.setBackground(Color.white);
	}

	private void buscarPersona() {
		String cedula = vf.txt_id.getText().trim();
		if (!validable.valDNI(cedula)) {
			JOptionPane.showMessageDialog(vf, "Por favor, ingrese una cédula válida para buscar.", "Validación", JOptionPane.WARNING_MESSAGE);
			vf.txt_id.requestFocusInWindow();
			return;
		}

		pdao = new personaDAO(new persona("", cedula, ""));
		try {
			persona encontrada = pdao.readPersona(); 
			if (encontrada != null) {
				vf.txt_nombre.setText(encontrada.getNombre()); 
				vf.txt_email.setText(encontrada.getEmail());   
				vf.txt_nombre.setBackground(Color.white);
				vf.txt_id.setBackground(Color.white);
				vf.txt_email.setBackground(Color.white);
				JOptionPane.showMessageDialog(vf, "Persona encontrada con éxito.", "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(vf, "No se encontró ninguna persona con la cédula ingresada.", "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(vf, "Error al buscar los datos.", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void eliminarPersona() {
		String cedula = vf.txt_id.getText().trim();
		if (!validable.valDNI(cedula)) {
			JOptionPane.showMessageDialog(vf, "Por favor, ingrese una cédula válida para eliminar.", "Validación", JOptionPane.WARNING_MESSAGE);
			vf.txt_id.requestFocusInWindow();
			return;
		}

		int confirmar = JOptionPane.showConfirmDialog(vf, "¿Está seguro de eliminar a la persona con cédula " + cedula + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
		if (confirmar == JOptionPane.YES_OPTION) {
			pdao = new personaDAO(new persona("", cedula, ""));
			try {
				if (pdao.deletePersona()) {
					JOptionPane.showMessageDialog(vf, "Registro eliminado correctamente.", "Eliminación", JOptionPane.INFORMATION_MESSAGE);
					limpiarCampos(); 
				} else {
					JOptionPane.showMessageDialog(vf, "No se pudo eliminar. Es posible que el registro no exista.", "Eliminación", JOptionPane.ERROR_MESSAGE);
				}
			} catch (IOException ex) {
				JOptionPane.showMessageDialog(vf, "Error al procesar la eliminación del registro.", "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	@Override
	public void focusGained(FocusEvent e) {
	}

	@Override
	public void focusLost(FocusEvent e) {}

	@Override
	public void insertUpdate(DocumentEvent e) { actualizarCampo(e); }

	@Override
	public void removeUpdate(DocumentEvent e) { actualizarCampo(e); }

	@Override
	public void changedUpdate(DocumentEvent e) { actualizarCampo(e); }

	public void validarFormulario() {
		boolean nombre = validable.valNames(vf.txt_nombre.getText());
		boolean cedula = validable.valDNI(vf.txt_id.getText());
		boolean email = validable.valEmail(vf.txt_email.getText());
		vf.btn_ok.setEnabled(nombre && cedula && email);
	}

	public void validarCampo(JTextField txt) {
		if (txt == vf.txt_nombre) {
			boolean estado = validable.valNames(txt.getText());
			txt.setBackground(estado ? Color.green : Color.red);
		}
		if (txt == vf.txt_id) {
			boolean estado = validable.valDNI(txt.getText());
			txt.setBackground(estado ? Color.green : Color.red);
		}
		if (txt == vf.txt_email) {
			boolean estado = validable.valEmail(txt.getText());
			txt.setBackground(estado ? Color.green : Color.red);
		}
	}

	public void actualizarCampo(DocumentEvent e) {
		if (e.getDocument() == vf.txt_nombre.getDocument()) {
			validarCampo(vf.txt_nombre);
		}
		if (e.getDocument() == vf.txt_id.getDocument()) {
			validarCampo(vf.txt_id);
		}
		if (e.getDocument() == vf.txt_email.getDocument()) {
			validarCampo(vf.txt_email);
		}
		validarFormulario();
	}

	private void save(String... data) {
		pdao = new personaDAO(new persona(data[0], data[2], data[1]));
		try {
			if (pdao.writePersona()) {
				JOptionPane.showMessageDialog(vf, "Registro exitoso", "Registro", JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (IOException e) {
			JOptionPane.showMessageDialog(vf, "Registro Fallido", "Registro", JOptionPane.ERROR_MESSAGE);
		}
	}
}
