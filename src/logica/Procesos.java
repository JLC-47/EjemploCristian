package logica;

public class Procesos {
	


	public boolean validarNota(String nota1Texto) {
		
		double n1=Double.parseDouble(nota1Texto);
		
		if (n1>=0 && n1 <=5 ) {
			return true;
		}else {
			return false;
		}
		
	}
	
	public double calcularPromedio(double n1, double n2, double n3) {
		
		double prom=(n1+n2+n3)/3;
		
		return prom;
		
		
	}
	
	
	

}
	