package Ejercicios20;
import java.util.Scanner;

//Control de ventas comerciales

public class Ejer_62 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        String registroclasificacion = "";
        String meta = "";
        String clasificacionfinal = "";
        int cant_vendedores = 0;
        int vendedor = 0;
        int registro = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        float venta = 0.0f;
        float valor_mayor = 0.0f;
        float valor_menor = 5001.0f;
        float sumaparcial = 0.0f;
        float sumageneral = 0.0f;
        float prom_parcial = 0.0f;
        float prom_general = 0.0f;

        //repite todo el proceso
        do {
            System.out.println("SISTEMA DE CONTROL DE VENTAS COMERCIALES");
            System.out.print("Ingrese la cantidad de vendedores: ");
            cant_vendedores = sc.nextInt();

            //Validacion de la cantidad de vendedores
            while (cant_vendedores <= 0) {
                System.out.print("Error, ingrese una cantidad válida (mayor a 0): ");
                cant_vendedores = sc.nextInt();
            }

            //recorre los vendedores
            for (vendedor = 1; vendedor <= cant_vendedores; vendedor++) {
                System.out.println("\nProcesando vendedor #"+vendedor+" de " + cant_vendedores);
                sumaparcial = 0;

                //10 registros por vendedor
                for (registro = 1; registro <= 10; registro++) {
                    System.out.print("Registro "+registro+" (total vendido, 100 a 5000 dólares): ");
                    venta = sc.nextFloat();

                    //Mientras: control de limites permitidos
                    while (venta < 100 || venta > 5000) {
                        totalRechazado++;
                        System.out.println("Registro inválido ($"+venta+"). Debe estar entre 100 y 5000.");
                        System.out.print("Ingrese nuevamente el registro "+registro+": ");
                        venta = sc.nextFloat();
                    }

                    totalValido++;
                    sumaparcial += venta;
                    sumageneral += venta;

                    //Identificacion de valores extremos
                    if (venta > valor_mayor) {
                        valor_mayor = venta;
                    }
                    if (venta < valor_menor) {
                        valor_menor = venta;
                    }

                    //avisos en los limites permitidos
                    if (venta == 100) {
                        System.out.println("Aviso: venta en el límite mínimo permitido.");
                    }
                    if (venta == 5000) {
                        System.out.println("Advertencia: límite máximo permitido.");
                    }

                    //Condicion si cumple o no la meta de venta
                    if (venta >= 2000) {
                        meta = "Cumple la meta de ventas";
                    } else {
                        meta = "No cumple la meta de ventas";
                    }

                    //Condicion segun que tantas ventas
                    if (venta <= 500) {
                        registroclasificacion = "Ventas bajas";
                        if (venta == 100) {
                            registroclasificacion += " (Venta mínima permitida)";
                        }
                    } else if (venta <= 1500) {
                        registroclasificacion = "Ventas moderadas";
                        if (venta >= 1300) {
                            registroclasificacion += " cercano a ventas altas";
                        }
                    } else if (venta <= 3500) {
                        registroclasificacion = "Ventas altas";
                    } else {
                        registroclasificacion = "Ventas sobresalientes";
                        if (venta >= 4800) {
                            registroclasificacion += " (Rendimiento extremo y excepcional)";
                        }
                    }
                    System.out.println("Clasificación: "+registroclasificacion+"\nMeta: " + meta);
                }

                //Resultados parciales del vendedor
                prom_parcial = sumaparcial / 10;
                System.out.printf("%nResumen vendedor #%d%nTotal parcial: $%.2f%nPromedio parcial: $%.2f%n", vendedor, sumaparcial, prom_parcial);
            }

            //Calculo y clasificacion final
            prom_general = sumageneral / totalValido;

            if (prom_general <= 1000) {
                if (valor_mayor >= 4800) {
                    clasificacionfinal = "RENDIMIENTO DESIGUAL CON DESTACADOS";
                } else {
                    clasificacionfinal = "RENDIMIENTO COMERCIAL BAJO";
                }
            } else {
                if (prom_general > 3000) {
                    clasificacionfinal = "RENDIMIENTO COMERCIAL SOBRESALIENTE";
                } else {
                    clasificacionfinal = "RENDIMIENTO COMERCIAL ADECUADO";
                }
            }

            //Informe final
            System.out.println("\nINFORME GENERAL");
            System.out.printf("Total procesado: $%.2f%n", sumageneral);
            System.out.println("Cantidad registros válidos: "+totalValido);
            System.out.println("Cantidad registros rechazados: "+totalRechazado);
            System.out.printf("Promedio general: $%.2f%n", prom_general);
            System.out.printf("Mayor valor registrado: $%.2f%n", valor_mayor);
            System.out.printf("Menor valor registrado: $%.2f%n", valor_menor);
            System.out.println("Clasificación final: "+clasificacionfinal);

            //Repetir el proceso
            System.out.print("\n¿Desea realizar otro análisis de vendedores? (Ingrese Si o No): ");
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