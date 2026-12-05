package Ejercicios20;
import java.util.Scanner;
//Sistema de facturacion

public class Ejer_58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        String registroclasificacion = "";
        String autorizacion = "";
        String clasificacionfinal = "";
        int cant_facturas = 0;
        int factura = 0;
        int registro = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        float importe = 0.0f;
        float impuesto = 0.0f;
        float valor_mayor = 0.0f;
        float valor_menor = 10001.0f;
        float sumaparcial = 0.0f;
        float sumageneral = 0.0f;
        float impuestoparcial = 0.0f;
        float impuestogeneral = 0.0f;
        float prom_parcial = 0.0f;
        float prom_general = 0.0f;

        //Hacer-Mientras: repite todo el proceso
        do {
            System.out.println("SISTEMA DE FACTURACIÓN");
            System.out.print("Ingrese la cantidad de facturas a procesar: ");
            cant_facturas = sc.nextInt();

            //Validacion de la cantidad de facturas
            while (cant_facturas <= 0) {
                System.out.print("Error, ingrese una cantidad válida (mayor a 0): ");
                cant_facturas = sc.nextInt();
            }

            //Para: recorre las facturas
            for (factura = 1; factura <= cant_facturas; factura++) {
                System.out.println("\nProcesando factura #"+factura+" de "+cant_facturas);
                sumaparcial = 0;
                impuestoparcial = 0;

                //Para anidado: 8 registros por factura
                for (registro = 1; registro <= 8; registro++) {
                    System.out.print("Registro "+registro+" (importe en dólares, 1 a 10000): ");
                    importe = sc.nextFloat();

                    //Mientras: controla que el dato sea valido
                    while (importe < 1 || importe > 10000) {
                        totalRechazado++;
                        System.out.println("Registro inválido ($"+importe+"). Debe estar entre 1 y 10000.");
                        System.out.print("Ingrese nuevamente el registro "+registro+": ");
                        importe = sc.nextFloat();
                    }

                    //Calculo del impuesto (IVA 15%)
                    impuesto = importe * 0.15f;

                    totalValido++;
                    sumaparcial += importe;
                    sumageneral += importe;
                    impuestoparcial += impuesto;
                    impuestogeneral += impuesto;

                    //Identificacion de valores extremos
                    if (importe > valor_mayor) {
                        valor_mayor = importe;
                    }
                    if (importe < valor_menor) {
                        valor_menor = importe;
                    }

                    //Condicion simple
                    if (importe == 10000) {
                        System.out.println("Aviso agregue en el límite máximo permitido.");
                    }

                    //Condicion doble
                    if (importe >= 1000) {
                        autorizacion = "Requiere autorización";
                    } else {
                        autorizacion = "Sin autorización requerida";
                    }

                    //Condicion multiple con decisiones anidadas
                    if (importe <= 100) {
                        registroclasificacion = "Factura menor";
                        if (importe < 10) {
                            registroclasificacion += " (Importe mínimo)";
                        }
                    } else if (importe <= 1000) {
                        registroclasificacion = "Factura estándar";
                        if (importe >= 800) {
                            registroclasificacion += " (Cercana a monto alto)";
                        }
                    } else if (importe <= 5000) {
                        registroclasificacion = "Factura alta";
                    } else {
                        registroclasificacion = "Factura de gran monto";
                        if (importe >= 9000) {
                            registroclasificacion += " (Extremo requiere auditoría)";
                        }
                    }
                    System.out.printf("Clasificación: %s y %s su IVA es: $%.2f%n", registroclasificacion, autorizacion, impuesto);
                }

                //Resultados parciales de la factura
                prom_parcial = sumaparcial / 8;
                System.out.printf("%nResumen factura #%d%nSubtotal: $%.2f%nIVA (15%%): $%.2f%nTotal con IVA: $%.2f%nPromedio parcial: $%.2f%n", factura, sumaparcial, impuestoparcial, sumaparcial + impuestoparcial, prom_parcial);
            }

            //Calculo y clasificacion final
            prom_general = sumageneral / totalValido;

            if (prom_general <= 1000) {
                if (valor_mayor >= 9000) {
                    clasificacionfinal = "PICOS DE FACTURACIÓN";
                } else {
                    clasificacionfinal = "FACTURACIÓN BAJA ESTABLE";
                }
            } else {
                if (prom_general > 5000) {
                    clasificacionfinal = "FACTURACIÓN DE GRAN VOLUMEN";
                } else {
                    clasificacionfinal = "FACTURACIÓN ALTA";
                }
            }

            //Informe final
            System.out.println("\nINFORME GENERAL");
            System.out.printf("Total procesado: $%.2f%n", sumageneral);
            System.out.printf("Total de impuestos (IVA 15%%): $%.2f%n", impuestogeneral);
            System.out.printf("Total con impuestos: $%.2f%n", sumageneral + impuestogeneral);
            System.out.println("Cantidad registros válidos: "+totalValido);
            System.out.println("Cantidad registros rechazados: "+totalRechazado);
            System.out.printf("Promedio general: $%.2f%n", prom_general);
            System.out.printf("Mayor valor registrado: $%.2f%n", valor_mayor);
            System.out.printf("Menor valor registrado: $%.2f%n", valor_menor);
            System.out.println("Clasificación final: "+clasificacionfinal);

            //Repetir el proceso 
            System.out.print("\n¿Desea realizar otro análisis de facturas? (Ingrese Si o No): ");
            repetir = sc.next();
            while (!repetir.equalsIgnoreCase("Si") && !repetir.equalsIgnoreCase("No")) {
                System.out.print("Ingrese una palabra válida (Si o No): ");
                repetir = sc.next();
            }
        } while (repetir.equalsIgnoreCase("Si"));
        System.out.println("Programa finalizado");
        sc.close();
    }
}