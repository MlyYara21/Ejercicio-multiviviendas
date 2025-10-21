
package multiviviendas;

import java.util.ArrayList;

public class Urbanizacion {
    private String nombre;
    
   private ArrayList<Vivienda> viviendas = new ArrayList<>();
public Urbanizacion() {
        viviendas = new ArrayList<>();
    }

    public void agregarVivienda(Vivienda v) {
        viviendas.add(v);
    }

   
    public double precioTotalViviendas() {
        double total = 0;
        for (Vivienda v : viviendas) {
            total += v.getPrecio();
        }
        return total;
    }

    // Precio total solo de los chalets
    public double precioTotalChalets() {
        double total = 0;
        for (Vivienda v : viviendas) {
            if (v instanceof Chalet) {
                total += v.getPrecio();
            }
        }
        return total;
    }

    public void mostrarViviendas() {
        for (Vivienda v : viviendas) {
            System.out.println(v);
        }
    }

    void addVivienda(Piso piso1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void addVivienda(Chalet chalet1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
