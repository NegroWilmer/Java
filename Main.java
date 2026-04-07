package automovil;

public class Main {

	public static void main(String[] args) {
		
Persona propietario = new Persona("Carlos Pérez");
        
        Automovil miAuto = new Automovil("Toyota", 2024, propietario, "Hibrido");
        

        Llanta llanta1 = new Llanta("Michelin");
        Llanta llanta2 = new Llanta("Michelin");
        Llanta llanta3 = new Llanta("Michelin");
        Llanta llanta4 = new Llanta("Michelin");
        
        miAuto.agregarLlantas(llanta1);
        miAuto.agregarLlantas(llanta2);
        miAuto.agregarLlantas(llanta3);
        miAuto.agregarLlantas(llanta4);
 
        Fabrica miFabrica = new Fabrica();
        
        miFabrica.agregarAutomovil(miAuto);
        
   
        miFabrica.mostrarAutos();

	}

}
