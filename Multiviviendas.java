
package multiviviendas;

public class Multiviviendas {

    
    public static void main(String[] args) {
       Piso piso1 = new Piso(3, 2, "Calle Mayor", 0, 80);
        Chalet chalet1 = new Chalet(10, true, "Urbanizacion Las Flores", 0, 150);
        Adosado adosado1 = new Adosado(2, "Calle Sevilla", 0, 110);

        // Crear la urbanizacion y añadir las viviendas con el método correcto
        Urbanizacion urbanizacion = new Urbanizacion();
        urbanizacion.agregarVivienda(piso1);
        urbanizacion.agregarVivienda(chalet1);
        urbanizacion.agregarVivienda(adosado1);

        // Mostrar las viviendas
        System.out.println("Viviendas en la urbanizacion:");
        urbanizacion.mostrarViviendas();

        // Mostrar precios totales
        System.out.println("Precio total de viviendas: " + urbanizacion.precioTotalViviendas());
        System.out.println("Precio total de chalets: " + urbanizacion.precioTotalChalets());

        // Mostrar impuesto municipal de un chalet
        System.out.println("Impuesto municipal chalet1: " + chalet1.impuestoMunicipal());

        // Aumentar precio de viviendas
        piso1.aumentarPrecio(5000);
        chalet1.aumentarPrecio(10000);
        adosado1.aumentarPrecio(7000);

        // Mostrar viviendas después del aumento
        System.out.println("Viviendas después de aumentar precio:");
        urbanizacion.mostrarViviendas();
    }
   }
    
