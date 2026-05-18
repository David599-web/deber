package model;

import java.io.IOException;

public class testModel {
	public static void main(String[] args) {
		persona p=new persona("Carolina Hernandez","caroH@gmail.com","0123456789");
		personaDAO pdao=new personaDAO(p);
		try {
			pdao.writePersona();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
