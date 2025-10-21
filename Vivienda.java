
package multiviviendas;



public abstract class Vivienda {
 
    private String calle;
    double precio;
    int superficieEnMetros;

    public Vivienda(String calle, double precio, int superficieEnMetros) {
        this.calle = calle;
        
        this.superficieEnMetros = superficieEnMetros;
        this.precio = calcularPrecio();
        
    }

    private double calcularPrecio() {
        return superficieEnMetros * 1000;
    }
  public abstract double impuestoMunicipal();
 


 public double getPrecio() {
        return precio;  
}
public void aumentarPrecio(int aumento) {
        this.precio += aumento;
    }
public void mostrarInfo() {
        System.out.println("Calle: " + calle);
        System.out.println("Superficie: " + superficieEnMetros + " m²");
        System.out.println("Precio: $" + precio);
        System.out.println("Impuesto municipal: $" + impuestoMunicipal());
    }
}


       
        
      
    
    

