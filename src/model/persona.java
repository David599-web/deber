package model;

import libreria_generica.generic;

public class persona {
	generic<String, String> gen;
	
	public persona() {
		super();
	}

	public persona(String nombre, String cedula, String email) {
		super();
		this.gen = new generic(nombre, email, cedula);
	}

	public String getNombre() {
		return gen.getAttribute1();
	}

	public void setNombre(String nombre) {
		this.gen.setAttribute1(nombre);
	}

	public String getEmail() {
		return gen.getAttribute2();
	}

	public void setEmail(String email) {
		this.gen.setAttribute2(email);
	}

	public String getCedula() {
		return gen.getAttribute3();
	}

	public void setCedula(String cedula) {
		this.gen.setAttribute3(cedula);
	}

	public String info() {
		return String.format("%s;%s;%s", getNombre(), getCedula(), getEmail());
	}
}