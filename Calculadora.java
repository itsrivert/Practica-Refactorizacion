import java.util.List;

public class Calculadora {
    private static final double DESCUENTO_VIP = 0.10;
    // SMELL: Nombre de método poco claro y parámetros que podrían ser un objeto
    public void p(List<Double> precios, String n, double imp, boolean vip) {
        double total = calcularSumaBase(precios);
        // SMELL: Código duplicado y números "mágicos" (0.10, 0.05)
        aplicarDescuentoOImpuesto(n, imp, vip, total);
        // SMELL: Más código duplicado (la impresión del nombre)
    }

    private void aplicarDescuentoOImpuesto(String nombre, double imp, boolean vip, double total) {
        if (vip) {
            total = total - (total * 0.10);
            System.out.println("Cliente VIP: " + nombre);
            System.out.println("Total con descuento: " + total);
        } else {
            total = total + (total * imp);
            System.out.println("Cliente Normal: " + nombre);
            System.out.println("Total con impuestos: " + total);
        }
    }

    private double calcularSumaBase(List<Double> precios) {
        double total = 0;
        // SMELL: Lógica de cálculo mezclada con impresión (Método Largo)
        for (Double d : precios) {
            total += d;
        }
        return total;
    }
}