
package multiviviendas;


public class Chalet extends Vivienda {
    
    private int numParcela;
    private boolean conPiscina;

    public Chalet(int numParcela, boolean conPiscina, String calle, double precio, int superficieEnMetros) {
        super(calle, precio, superficieEnMetros);
        this.numParcela = numParcela;
        this.conPiscina = conPiscina;
    }
    
    
   
    public double calcularPrecio() {
        return superficieEnMetros * 1300;
    } 
    @Override
    public double impuestoMunicipal() {
        double impuesto = getPrecio() * 0.05;
        if (conPiscina) {
            impuesto += 200;
        }
        return impuesto;
    
}
    
    @Override
    public void aumentarPrecio(int aumento) {
        this.precio += aumento;
}
 @Override
public void mostrarInfo() {
    super.mostrarInfo();
     System.out.println("Numero de parcalas: " + numParcela);
          System.out.println("Con piscina: "+ conPiscina);
}
}