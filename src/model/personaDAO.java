package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class personaDAO {
	private persona p;
	private final String RUTA_ARCHIVO = "src/archivos/usuario.txt";

	public personaDAO() {
		super();
		this.p = new persona();
	}

	public personaDAO(persona p) {
		super();
		this.p = p;
	}

	public boolean writePersona() throws IOException {
		FileWriter out = new FileWriter(RUTA_ARCHIVO, true);
		out.write(p.info() + "\n");
		out.close();
		return true;
	}

	public persona readPersona() throws IOException {
		File f = new File(RUTA_ARCHIVO);
		if (!f.exists()) {
			return null;
		}

		BufferedReader br = new BufferedReader(new FileReader(f));
		String linea;
		
		while ((linea = br.readLine()) != null) {
			String[] datos = linea.split(";");
			if (datos.length >= 3) {
				String nombreArchivo = datos[0].trim();
				String cedulaArchivo = datos[1].trim();
				String emailArchivo = datos[2].trim();
				
				if (cedulaArchivo.equals(this.p.getCedula())) {
					br.close();
					return new persona(nombreArchivo, cedulaArchivo, emailArchivo);
				}
			}
		}
		br.close();
		return null;
	}

	public boolean deletePersona() throws IOException {
		File archivoOriginal = new File(RUTA_ARCHIVO);
		if (!archivoOriginal.exists()) {
			return false;
		}

		File archivoTemporal = new File("src/archivos/temp_usuario.txt");
		BufferedReader br = new BufferedReader(new FileReader(archivoOriginal));
		PrintWriter pw = new PrintWriter(new FileWriter(archivoTemporal));
		String linea;
		boolean encontrado = false;
		
		while ((linea = br.readLine()) != null) {
			String[] datos = linea.split(";");
			if (datos.length >= 3) {
				String cedulaArchivo = datos[1].trim();
				if (cedulaArchivo.equals(this.p.getCedula())) {
					encontrado = true;
					continue;
				}
			}
			pw.println(linea);
		}
		
		br.close();
		pw.close();
		
		if (encontrado) {
			if (archivoOriginal.delete()) {
				archivoTemporal.renameTo(archivoOriginal);
			} else {
				throw new IOException("No se pudo eliminar el archivo original para actualizar los datos.");
			}
		} else {
			archivoTemporal.delete();
		}
		
		return encontrado;
	}
}