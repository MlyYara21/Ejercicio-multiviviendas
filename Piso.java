
package multiviviendas;



public class Piso extends Vivienda {
    private int planta;
    private int puerta;

    public Piso(int planta, int puerta, String calle, double precio, int superficieEnMetros) {
        super(calle, precio, superficieEnMetros);
        this.planta = planta;
        this.puerta = puerta;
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
     System.out.println("Planta: " + planta);
          System.out.println("Puerta: "+ puerta);
}
         


}
