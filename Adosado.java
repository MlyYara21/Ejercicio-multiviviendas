
package multiviviendas;


public class Adosado extends Vivienda{
    
    private int numPlantas;
     
    public Adosado(int numPlantas, String calle, double precio, int superficieEnMetros) {
        super(calle, precio, superficieEnMetros);
        this.numPlantas = numPlantas;
    }
    
       @Override
    public double impuestoMunicipal() {
        return getPrecio() * 0.05;
    }       
    @Override
    public void aumentarPrecio(int aumento) {
        this.precio += aumento;

}
     @Override
public void mostrarInfo() {
    super.mostrarInfo();
    System.out.println("Numero de plantas: " + numPlantas);
    
}
    }

