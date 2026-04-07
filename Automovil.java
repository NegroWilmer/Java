package automovil;

import java.util.ArrayList;
import java.util.List;

public class Automovil {
	private String marca;
	private int modelo;
	private Motor motor;
	private Persona propietario;
	private List<Llanta> llantas;
	public Automovil(String marca, int modelo, Persona propietario, String tipoMotor) {
	
		this.marca = marca;
		this.modelo = modelo;
		this.propietario = propietario;
		
		this.motor = new Motor(tipoMotor); 
	    
	    this.llantas = new ArrayList<>();
	}
	
	
	@Override
	public String toString() {
		return "Automovil [marca=" + marca + ", modelo=" + modelo + ", motor=" + motor + ", propietario=" + propietario
				+ ", llantas=" + llantas + "]";
	}


	public void agregarLlantas(Llanta llanta) {
		
		if (this.llantas.size() < 4) { 
            this.llantas.add(llanta);
        } else {
            System.out.println("Pa' el carrito esta listo");
        }
	}
	
	
	

}
