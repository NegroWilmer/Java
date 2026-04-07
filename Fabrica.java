package automovil;

import java.util.ArrayList;
import java.util.List;

public class Fabrica {
    private List<Automovil> listaAutomoviles; 
   
    public Fabrica() {
        this.listaAutomoviles = new ArrayList<>();
    }

 
    public void agregarAutomovil(Automovil automovil) {
        this.listaAutomoviles.add(automovil);
    }


    public void mostrarAutos() {
        System.out.println("La Fabrica tiene estos autos");
        for (Automovil auto : listaAutomoviles) {
            System.out.println(auto.toString());
        }
    }
}
