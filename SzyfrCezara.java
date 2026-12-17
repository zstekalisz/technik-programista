package zste.cwiczenia;

import java.util.Objects;

public class SzyfrCezara {
	
	private static String[] litery = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", 
			"p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
	
	private static final String spacja = " ";

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public static String zaszyfruj(String wiadomosc, int klucz) {
		StringBuilder b = new StringBuilder();
		String[] zaszyfrowana = new String[26];
		zaszyfrujTablice(klucz, zaszyfrowana);
		String[] split = wiadomosc.split("");
		for(int i = 0; i<split.length; i++) {
			String litera = split[i];
			int index = znajdzIndex(litera);
			if(index>=0) {
				b.append(zaszyfrowana[index]);
			}else {
				b.append(spacja);
			}
			
		}
		
		return b.toString();
	}

	public static int znajdzIndex(String litera) {
		for(int j = 0; j<litery.length; j++) {
			if(Objects.equals(litera, litery[j])) {
				return j;
			}
		}
		return -1;
	}

	private static void zaszyfrujTablice(int klucz, String[] zaszyfrowana) {
		if(klucz>0) {
			for(int i = 0; i<litery.length; i++) {
				if(i-klucz>=0) {
					String znak = litery[i];
					zaszyfrowana[i-klucz] = znak;
				}else {
					String znak = litery[i];
					zaszyfrowana[i-klucz+litery.length] = znak;
				}
			}
		}else if(klucz<0) {
			for(int i = 0; i<litery.length; i++) {
				if(i-klucz<=25) {
					String znak = litery[i];
					zaszyfrowana[i-klucz] = znak;
				}else {
					String znak = litery[i];
					zaszyfrowana[i-klucz-litery.length] = znak;
				}
			}
		}else {
			zaszyfrowana = litery;
		}
	}
	
	public static String odszyfruj(String wiadomosc, int klucz) {
		StringBuilder b = new StringBuilder();
		
		return b.toString();
	}

}
