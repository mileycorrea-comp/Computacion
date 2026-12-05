package Ejercicios20;
import java.util.Scanner;

public class Ejer_53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;

        //do-while que repite la operación 
        do {
            System.out.println("SISTEMA DE CONTROL DE CONSUMO ELÉCTRICO");

            System.out.print("Ingrese la cantidad de medidores a procesar (1-8): ");
            int cantidadMedidores = sc.nextInt();

            // Validación cantidad de medidores
            while (cantidadMedidores <= 0) {
                System.out.print("Error por favor ingrese una cantidad válida (mayor a 0): ");
                cantidadMedidores = sc.nextInt();
            }

            // Variables para resultados generales
            float sumaGeneral = 0.0f;
            int totalValidos = 0;
            int totalRechazados = 0;
            float mayorValor = 0;
            float menorValor = 1001; 

            //for que recorre los medidores principales
            for (int medidor = 1; medidor <= cantidadMedidores; medidor++) {
                System.out.println("Procesando Medidor #" +medidor+ " de 8");
                float sumaParcial = 0;

                //for para los 8 registros
                for (int registro = 1; registro <= 8; registro++) {
                    System.out.print("Registro " + registro + " (1 a 1000 kWh): ");
                    float consumo = sc.nextFloat();

                    //limite del dato entre 1 y 1000
                    while (consumo < 1 || consumo > 1000) {
                        totalRechazados++;
                        System.out.println("Registro inválido (" + consumo + " kWh). Debe estar entre 1 y 1000.");
                        System.out.print("\nIngrese nuevamente el registro " + registro + ": ");
                        consumo = sc.nextFloat();
                    }

                    totalValidos++;
                    sumaParcial += consumo;
                    sumaGeneral += consumo;

                    //Identificación de valores extremos
                    if (consumo > mayorValor) {
                        mayorValor = consumo;
                    }
                    if (consumo < menorValor) {
                        menorValor = consumo;
                    }

                    //Clasificación del registro
                    String clasificacionRegistro = "";
                    if (consumo <= 300) {
                        clasificacionRegistro = "Consumo Bajo";
                        if (consumo <= 50) {
                            clasificacionRegistro += " (Consumo Mínimo)";
                        }
                    } else if (consumo <= 700) {
                        clasificacionRegistro = "Consumo Moderado";  
                        if (consumo >= 600) {
                            clasificacionRegistro += " (Cercano al límite estándar)";
                        }
                    } else {
                        clasificacionRegistro = "Consumo Alto";
                        if (consumo >= 900) {
                            clasificacionRegistro += " (EXTREMO CRÍTICO)";
                        }
                    }
                    System.out.println("Clasificación: " + clasificacionRegistro);
                }

                // Resultados parciales del medidor
                float promedioParcial = sumaParcial / 8;
                System.out.printf("Resumen Medidor #%d | Total parcial: %.2f kWh | Promedio parcial: %.2f kWh%n", medidor, sumaParcial, promedioParcial);
            }
            // Cálculo final
            float promedioGeneral = sumaGeneral / totalValidos;
            String clasificacionFinal = "";

            //Clasificación final 
            if (promedioGeneral <= 500) {
                if (mayorValor >= 900) {
                    clasificacionFinal = "PICOS CRÍTICOS (Revisar valores extremos)";
                } else {
                    clasificacionFinal = "OPERACIÓN EFICIENTE";
                }
            } else {
                if (promedioGeneral > 750) {
                    clasificacionFinal = "SOBRECONSUMO GENERAL";
                } else {
                    clasificacionFinal = "CONSUMO ELEVADO - PRECAUCION";
                }
            }
            //Informe final de los datos
            System.out.println("\nINFORMACIÓN GENERAL");
            System.out.printf("\nTotal de energía procesada : %.2f kWh%n", sumaGeneral);
            System.out.println("Cantidad registros válidos : " + totalValidos);
            System.out.println("Cantidad registros rechaz. : " + totalRechazados);
            System.out.printf("Promedio general : %.2f kWh%n", promedioGeneral);
            System.out.printf("Mayor valor registrado : %.2f kWh%n", mayorValor);
            System.out.printf("Menor valor registrado : %.2f kWh%n", menorValor);
            System.out.println("Clasificación final : " + clasificacionFinal);

            // Preguntar si se debe repetir
            System.out.print("\n¿Desea realizar otro análisis de medidores? (Ingrese S o N): ");
            repetir = sc.next().charAt(0);

        } while (repetir == 'S' || repetir == 's');

        System.out.println("Programa finalizado.");
        sc.close();
    }
}
