package Ejercicios20;
import java.util.Scanner;

//Control de asistencia

public class Ejer_57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        String registroclasificacion = "";
        String jornada = "";
        String clasificacionfinal = "";
        int cant_trabajadores = 0;
        int trabajador = 0;
        int registro = 0;
        int horas = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int valor_mayor = -1;
        int valor_menor = 241;
        int sumaparcial = 0;
        int sumageneral = 0;
        float prom_parcial = 0.0f;
        float prom_general = 0.0f;

        //repite todo el proceso
        do {
            System.out.println("SISTEMA DE CONTROL DE ASISTENCIA");

            //Se reinician los acumuladores
            valor_mayor = -1;
            valor_menor = 241;

            System.out.print("Ingrese la cantidad de trabajadores: ");
            cant_trabajadores = sc.nextInt();

            //Validacion de la cantidad de trabajadores
            while (cant_trabajadores <= 0) {
                System.out.print("Error, ingrese una cantidad válida (mayor a 0): ");
                cant_trabajadores = sc.nextInt();
            }

            //recorre los trabajadores
            for (trabajador = 1; trabajador <= cant_trabajadores; trabajador++) {
                System.out.println("\nProcesando trabajador #"+trabajador+" de "+cant_trabajadores);
                sumaparcial = 0;

                //8 registros por trabajador
                for (registro = 1; registro <= 8; registro++) {
                    System.out.print("Registro "+registro+" (horas trabajadas, 0 a 240): ");
                    horas = sc.nextInt();

                    //controla que el dato sea valido
                    while (horas < 0 || horas > 240) {
                        totalRechazado++;
                        System.out.println("Registro inválido ("+horas+" horas). Debe estar entre 0 y 240.");
                        System.out.print("Ingrese nuevamente el registro "+registro+": ");
                        horas = sc.nextInt();
                    }

                    totalValido++;
                    sumaparcial += horas;
                    sumageneral += horas;

                    //Identificacion de valores extremos
                    if (horas > valor_mayor) {
                        valor_mayor = horas;
                    }
                    if (horas < valor_menor) {
                        valor_menor = horas;
                    }

                    //Condiciones simples
                    if (horas == 0) {
                        System.out.println("Aviso: sin horas trabajadas en este registro.");
                    }
                    if (horas == 240) {
                        System.out.println("Aviso: registro en el límite máximo permitido.");
                    }

                    //Condicion doble
                    if (horas >= 160) {
                        jornada = "Cumple jornada mensual";
                    } else {
                        jornada = "No cumple jornada mensual";
                    }

                    //Condicion multiple con decisiones anidadas
                    if (horas <= 40) {
                        registroclasificacion = "Asistencia mínima";
                        if (horas == 0) {
                            registroclasificacion += " (Ausencia total)";
                        }
                    } else if (horas <= 120) {
                        registroclasificacion = "Asistencia parcial";
                        if (horas >= 100) {
                            registroclasificacion += " (Cercana a jornada completa)";
                        }
                    } else if (horas <= 180) {
                        registroclasificacion = "Asistencia completa";
                    } else {
                        registroclasificacion = "Asistencia con horas extra";
                        if (horas >= 220) {
                            registroclasificacion += " (Extremo con posible sobrecarga laboral)";
                        }
                    }
                    System.out.println("Clasificación: "+registroclasificacion+" con su jornada de: "+jornada);
                }

                //Resultados parciales del trabajador
                prom_parcial = (float) sumaparcial / 8;
                System.out.printf("%nResumen trabajador #%d%nTotal parcial: %d horas%nPromedio parcial: %.2f horas%n", trabajador, sumaparcial, prom_parcial);
            }

            //Calculo y clasificacion final
            prom_general = (float) sumageneral / totalValido;

            if (prom_general <= 120) {
                if (valor_mayor >= 220) {
                    clasificacionfinal = "PICOS DE SOBRECARGA";
                } else {
                    clasificacionfinal = "ASISTENCIA BAJA";
                }
            } else {
                if (prom_general > 180) {
                    clasificacionfinal = "SOBRECARGA GENERAL";
                } else {
                    clasificacionfinal = "ASISTENCIA ADECUADA";
                }
            }

            //Informe final
            System.out.println("\nINFORME GENERAL");
            System.out.println("Total de horas procesadas: "+sumageneral+" horas");
            System.out.println("Cantidad registros válidos: "+totalValido);
            System.out.println("Cantidad registros rechazados: "+totalRechazado);
            System.out.printf("Promedio general: %.2f horas%n", prom_general);
            System.out.println("Mayor valor registrado: "+valor_mayor+" horas");
            System.out.println("Menor valor registrado: "+valor_menor+" horas");
            System.out.println("Clasificación final: "+clasificacionfinal);

            //Repetir el proceso
            System.out.print("\n¿Desea realizar otro análisis de trabajadores? (Ingrese Si o No): ");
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