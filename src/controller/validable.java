package controller;

public interface validable {
	public static boolean valNames(String names) {
		return names.matches("^([A-Z][a-zá-ú]+\s?){2,4}$");
	}
	public static boolean valDNI(String dni) {
		return dni.matches("^[0-2][0-9]{8}[-]?[0-9]$");
	}
	public static boolean valEmail(String email) {
		return email.matches("^\\w+[@]([a-z]{2,4}[.]?){2,4}$");
	}
}
