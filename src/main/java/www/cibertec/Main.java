package www.cibertec;

public class Main {

    public static void main(String[] args) {
        // Declaracion de variables
        String nombreMarca;
        int marca;
        int cantidad;
        double precio;
        double importeCompra;
        double importeDescuento;
        double importePagar;
        int lapicero;
        boolean esVentaValida;

        // Entrada de datos
        marca = 1;
        cantidad = 12;

        // Validacion
        esVentaValida = cantidad > 0;

        if (esVentaValida) {
            // Proceso de calculo
            nombreMarca = obtenerNombreMarca(marca);
            precio = obtenerPrecio(marca);
            importeCompra = calcularImporteCompra(precio, cantidad);
            importeDescuento = calcularImporteDescuento(cantidad, importeCompra);
            importePagar = calcularImportePagar(importeCompra, importeDescuento);
            lapicero = calcularLapiceros(cantidad);

            // Salida de datos
            imprimir(nombreMarca, importeCompra, importeDescuento, importePagar, lapicero);
        }
    }

    public static String obtenerNombreMarca(int marca) {
        switch (marca) {
            case 0: return "Palmolive";
            case 1: return "Nivea";
            case 2: return "Rexona";
            case 3: return "Neko";
        }
        return "";
    }

    public static double obtenerPrecio(int marca) {
        switch (marca) {
            case 0: return 5.2;
            case 1: return 8.2;
            case 2: return 6.5;
            case 3: return 7.4;
        }
        return 0.0;
    }

    public static double calcularImporteCompra(double precio, int cantidad) {
        return precio * cantidad;
    }

    public static double calcularImporteDescuento(int cantidad, double importeCompra) {
        if (cantidad >= 18) {
            return importeCompra * 0.125;
        } else if (cantidad >= 12) {
            return importeCompra * 0.10;
        } else if (cantidad >= 6) {
            return importeCompra * 0.075;
        } else {
            return 0.0;
        }
    }

    public static double calcularImportePagar(double importeCompra, double importeDescuento) {
        return importeCompra - importeDescuento;
    }

    public static int calcularLapiceros(int cantidad) {
        if (cantidad < 12) {
            return 2;
        } else if (cantidad < 24) {
            return 4;
        } else if (cantidad < 36) {
            return cantidad;
        } else {
            return 2 * cantidad;
        }
    }

    public static void imprimir(String marca, double compra, double descuento, double pagar, int lapicero) {
        System.out.println("SALIDA DE RESULTADOS\n");

        for (int i = 1; i <= 1; i++) {
            System.out.println("Producto\t\t: " + marca);
        }

        System.out.println("Importe Compra\t: S/ " + compra);
        System.out.println("Importe Descuento\t: S/ " + descuento);
        System.out.println("Importe Pagar\t: S/ " + pagar);
        System.out.println("Lapiceros\t\t: " + lapicero);
    }
}