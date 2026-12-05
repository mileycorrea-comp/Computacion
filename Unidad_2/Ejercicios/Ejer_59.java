package Ejercicios20;
import java.util.Scanner;

//Administración de una academia

public class Ejer_59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        String registroclasificacion = "";
        String estado = "";
        String clasificacionfinal = "";
        int cant_participantes = 0;
        int participante = 0;
        int registro = 0;
        int puntos = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int valor_mayor = -1;
        int valor_menor = 101;
        int sumaparcial = 0;
        int sumageneral = 0;
        float prom_parcial = 0.0f;
        float prom_general = 0.0f;

        //repite todo el proceso
        do {
            System.out.println("SISTEMA DE ADMINISTRACIÓN DE UNA ACADEMIA");


            System.out.print("Ingrese la cantidad de participantes: ");
            cant_participantes = sc.nextInt();

            //Validacion de la cantidad de participantes
            while (cant_participantes <= 0) {
                System.out.print("Error, ingrese una cantidad válida (mayor a 0): ");
                cant_participantes = sc.nextInt();
            }

            //Recorre los participantes
            for (participante = 1; participante <= cant_participantes; participante++) {
                System.out.println("\nProcesando participante #"+participante+" de "+cant_participantes);
                sumaparcial = 0;

                //8 registros por participante
                for (registro = 1; registro <= 8; registro++) {
                    System.out.print("Registro "+registro+" (nivel alcanzado, 0 a 100 puntos): ");
                    puntos = sc.nextInt();

                    //Validacion de los datos /puntos
                    while (puntos < 0 || puntos > 100) {
                        totalRechazado++;
                        System.out.println("Registro inválido ("+puntos+" puntos). Debe estar entre 0 y 100.");
                        System.out.print("Ingrese nuevamente el registro "+registro+": ");
                        puntos = sc.nextInt();
                    }

                    totalValido++;
                    sumaparcial += puntos;
                    sumageneral += puntos;

                    //Identificacion de valores extremos
                    if (puntos > valor_mayor) {
                        valor_mayor = puntos;
                    }
                    if (puntos < valor_menor) {
                        valor_menor = puntos;
                    }

                    //Condiciones para limite de puntos
                    if (puntos == 0) {
                        System.out.println("Advertencia el participante no obtuvo puntos en este registro.");
                    }
                    if (puntos == 100) {
                        System.out.println("Advertencia puntaje máximo alcanzado.");
                    }

                    if (puntos >= 60) {
                        estado = "Aprobado";
                    } else {
                        estado = "Reprobado";
                    }

                    if (puntos <= 30) {
                        registroclasificacion = "Nivel inicial";
                        if (puntos == 0) {
                            registroclasificacion += " Sin avance";
                        }
                    } else if (puntos <= 60) {
                        registroclasificacion = "Nivel básico";
                        if (puntos >= 55) {
                            registroclasificacion += " cercano a aprobar";
                        }
                    } else if (puntos <= 85) {
                        registroclasificacion = "Nivel intermedio";
                    } else {
                        registroclasificacion = "Nivel avanzado";
                        if (puntos >= 95) {
                            registroclasificacion += " (Extremo desempeño sobresaliente)";
                        }
                    }
                    System.out.println("Clasificación: "+registroclasificacion+" \nEstado: " + estado);
                }

                //Resultados parciales del participante
                prom_parcial = (float) sumaparcial / 8;
                System.out.printf("%nResumen participante #%d%nTotal parcial: %d puntos%nPromedio parcial: %.2f puntos%n", participante, sumaparcial, prom_parcial);
            }

            //Calculo y clasificacion final
            prom_general = (float) sumageneral / totalValido;

            if (prom_general <= 50) {
                if (valor_mayor >= 95) {
                    clasificacionfinal = "PROGRESO DESIGUAL CON DESTACADOS";
                } else {
                    clasificacionfinal = "PROGRESO BAJO";
                }
            } else {
                if (prom_general > 80) {
                    clasificacionfinal = "PROGRESO SOBRESALIENTE";
                } else {
                    clasificacionfinal = "PROGRESO ADECUADO";
                }
            }

            //Informe final
            System.out.println("\nINFORME GENERAL");
            System.out.println("Total de puntos procesados: "+sumageneral+" puntos");
            System.out.println("Cantidad registros válidos: "+totalValido);
            System.out.println("Cantidad registros rechazados: "+totalRechazado);
            System.out.printf("Promedio general: %.2f puntos%n", prom_general);
            System.out.println("Mayor valor registrado: "+valor_mayor+" puntos");
            System.out.println("Menor valor registrado: "+valor_menor+" puntos");
            System.out.println("Clasificación final: "+clasificacionfinal);

            //Repetir el proceso 
            System.out.print("\n¿Desea realizar otro análisis de participantes? (Ingrese Si o No): ");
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