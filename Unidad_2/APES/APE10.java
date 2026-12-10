package APES;
import java.util.Scanner;
public class APE10 {
    public static void main(String[] args) {
        Scanner compra = new Scanner(System.in);
        int clientes = 1;
        int contador = 1;
        int prod = 0;
        float total = 0.0f; 
        float total_dia = 0.0f;
        float precio = 0.0f;
        float CAFE = 1.5f;
        float SANDWICH = 2.5f;
        float JUGO_NATURAL = 2.00f;
        String repetir = "" ;
        String nombre = "";
        int cant = 0;

        System.out.println("FACTURACION CAFETERIA");
        do {
            System.out.println("Ingrese a cuantos clientes va a atender");
            clientes = compra.nextInt();
        } while (clientes <= 0);
        do {
            System.out.println("Ingrese el nombre del cliente: "+contador);
            nombre = compra.next();
            total = 0.0f;
        do {    
                do { 
                    //Límite para los 3 productos
                    do {
                        System.out.println("Precios por producto: Cafe = 1.5 ; Sandwich = 2.5 ; Jugo natural = 2.0");
                        System.out.println("Ingrese el producto consumido (1 = cafe, 2 = sandwich, 3 = jugo natural): ");
                        prod = compra.nextInt();
                        if (prod < 1 || prod > 3) 
                            System.out.println("Error. Producto no valido");
                    } while (prod < 1 || prod > 3);

                    do {
                        System.out.println("Ingrese la cantidad del producto: ");
                        cant = compra.nextInt();
                        if (cant <= 0) 
                            System.out.println("Error. Ingrese un valor valido");
                    } while (cant <= 0);
            
                    //Se define los precios de cada producto
                    if (prod == 1) {
                        precio = CAFE;
                    } else if (prod == 2) {
                        precio = SANDWICH;
                    } else if (prod == 3) {
                        precio = JUGO_NATURAL;
                    }
                    total += precio * cant;
                
                    System.out.println("Desea agregar otro producto? (si/no)");
                    repetir = compra.next();
                } while (repetir.equalsIgnoreCase("si"));

                total_dia = total_dia + total;
                System.out.println("Estimado cliente "+nombre+" su total a pagar es: $"+total);
                contador++;
        
            } while (contador <= clientes);

            System.out.println("¿Desea realizar otra facturación?");
            repetir = compra.next();
            System.out.println("\nTotal recaudado en el dia es: $"+total_dia);  
        
        } while (repetir.equalsIgnoreCase("Si"));
        compra.close();
    }
}  