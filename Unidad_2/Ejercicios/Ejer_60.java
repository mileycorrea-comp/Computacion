package Ejercicios20;
import java.util.Scanner;

//Sistema de distribución logística

public class Ejer_60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        String registroclasificacion = "";
        String meta = "";
        String clasificacionfinal = "";
        int cant_repartidores = 0;
        int repartidor = 0;
        int registro = 0;
        int paquetes = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int valor_mayor = -1;
        int valor_menor = 501;
        int sumaparcial = 0;
        int sumageneral = 0;
        float prom_parcial = 0.0f;
        float prom_general = 0.0f;

        //repite todo el proceso
        do {
            System.out.println("SISTEMA DE DISTRIBUCIÓN LOGÍSTICA");

            System.out.print("Ingrese la cantidad de repartidores: ");
            cant_repartidores = sc.nextInt();

            //Validacion de la cantidad de repartidores
            while (cant_repartidores <= 0) {
                System.out.print("Error, ingrese una cantidad válida (mayor a 0): ");
                cant_repartidores = sc.nextInt();
            }

            //recorre los repartidores
            for (repartidor = 1; repartidor <= cant_repartidores; repartidor++) {
                System.out.println("\nProcesando repartidor #"+repartidor+" de " + cant_repartidores);
                sumaparcial = 0;

                //Para anidado: 8 registros por repartidor
                for (registro = 1; registro <= 8; registro++) {
                    System.out.print("Registro "+registro+" (entregas realizadas, 0 a 500 paquetes): ");
                    paquetes = sc.nextInt();

                    //Mientras: controla que el dato sea valido
                    while (paquetes < 0 || paquetes > 500) {
                        totalRechazado++;
                        System.out.println("Registro inválido ("+paquetes+" paquetes). Debe estar entre 0 y 500.");
                        System.out.print("Ingrese nuevamente el registro "+registro+": ");
                        paquetes = sc.nextInt();
                    }

                    totalValido++;
                    sumaparcial += paquetes;
                    sumageneral += paquetes;

                    //Identificacion de valores extremos
                    if (paquetes > valor_mayor) {
                        valor_mayor = paquetes;
                    }
                    if (paquetes < valor_menor) {
                        valor_menor = paquetes;
                    }

                    //Condiciones para limitar las entregas
                    if (paquetes == 0) {
                        System.out.println("Aviso: el repartidor no realizó entregas en este registro.");
                    }
                    if (paquetes == 500) {
                        System.out.println("Advertencia: límite máximo permitido.");
                    }

                    //Condicion doble
                    if (paquetes >= 300) {
                        meta = "Cumple la meta de entregas";
                    } else {
                        meta = "No cumple la meta de entregas";
                    }

                    //Condicion y contexto de entrega de paquetes
                    if (paquetes <= 100) {
                        registroclasificacion = "Pocas entregas";
                        if (paquetes == 0) {
                            registroclasificacion += " (Sin entregas)";
                        }
                    } else if (paquetes <= 250) {
                        registroclasificacion = "Entregas moderadas";
                        if (paquetes >= 225) {
                            registroclasificacion += " cercano a entregas altas";
                        }
                    } else if (paquetes <= 400) {
                        registroclasificacion = "Entregas altas";
                    } else {
                        registroclasificacion = "Entregas sobresalientes";
                        if (paquetes >= 475) {
                            registroclasificacion += " (Rendimiento extremo y excepcional)";
                        }
                    }
                    System.out.println("Clasificación: "+registroclasificacion+"\nMeta: " + meta);
                }

                //Resultados parciales del repartidor
                prom_parcial = (float) sumaparcial / 8;
                System.out.printf("%nResumen repartidor #%d%nTotal parcial: %d paquetes%nPromedio parcial: %.2f paquetes%n", repartidor, sumaparcial, prom_parcial);
            }

            //Calculo y clasificacion final
            prom_general = (float) sumageneral / totalValido;

            if (prom_general <= 150) {
                if (valor_mayor >= 475) {
                    clasificacionfinal = "RENDIMIENTO DESIGUAL CON DESTACADOS";
                } else {
                    clasificacionfinal = "CUMPLIMIENTO BAJO";
                }
            } else {
                if (prom_general > 350) {
                    clasificacionfinal = "CUMPLIMIENTO SOBRESALIENTE";
                } else {
                    clasificacionfinal = "CUMPLIMIENTO ADECUADO";
                }
            }

            //Informe final
            System.out.println("\nINFORME GENERAL");
            System.out.println("Total de paquetes procesados: "+sumageneral+" paquetes");
            System.out.println("Cantidad registros válidos: "+totalValido);
            System.out.println("Cantidad registros rechazados: "+totalRechazado);
            System.out.printf("Promedio general: %.2f paquetes%n", prom_general);
            System.out.println("Mayor valor registrado: "+valor_mayor+" paquetes");
            System.out.println("Menor valor registrado: "+valor_menor+" paquetes");
            System.out.println("Clasificación final: "+clasificacionfinal);

            //Repetir el proceso
            System.out.print("\n¿Desea realizar otro análisis de repartidores? (Ingrese Si o No): ");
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