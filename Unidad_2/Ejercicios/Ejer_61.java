package Ejercicios20;
import java.util.Scanner;

//Sistema de calificaciones académicas

public class Ejer_61 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        String registroclasificacion = "";
        String estado = "";
        String clasificacionfinal = "";
        int cant_estudiantes = 0;
        int estudiante = 0;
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
            System.out.println("SISTEMA DE CALIFICACIONES ACADÉMICAS");

            System.out.print("Ingrese la cantidad de estudiantes: ");
            cant_estudiantes = sc.nextInt();

            //Validacion de la cantidad de estudiantes
            while (cant_estudiantes <= 0) {
                System.out.print("Error, ingrese una cantidad válida (mayor a 0): ");
                cant_estudiantes = sc.nextInt();
            }

            //Para: recorre los estudiantes
            for (estudiante = 1; estudiante <= cant_estudiantes; estudiante++) {
                System.out.println("\nProcesando estudiante #"+estudiante+" de "+cant_estudiantes);
                sumaparcial = 0;

                //10 registros por estudiante
                for (registro = 1; registro <= 10; registro++) {
                    System.out.print("Registro "+registro+" (promedio, 0 a 100 puntos): ");
                    puntos = sc.nextInt();

                    //control de limites permitidos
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

                    //avisos en los limites permitidos
                    if (puntos == 0) {
                        System.out.println("Aviso: el estudiante está en el límite mínimo permitido.");
                    }
                    if (puntos == 100) {
                        System.out.println("Advertencia: límite máximo permitido.");
                    }

                    //Condicion pasa o no pasa 
                    if (puntos >= 70) {
                        estado = "Aprobado";
                    } else {
                        estado = "Reprobado";
                    }

                    //Condicion multiple segun el rendimiento
                    if (puntos <= 40) {
                        registroclasificacion = "Rendimiento deficiente";
                        if (puntos == 0) {
                            registroclasificacion += "sin puntaje";
                        }
                    } else if (puntos <= 70) {
                        registroclasificacion = "Rendimiento regular";
                        if (puntos >= 65) {
                            registroclasificacion += " cercano a aprobar";
                        }
                    } else if (puntos <= 90) {
                        registroclasificacion = "Rendimiento bueno";
                    } else {
                        registroclasificacion = "Rendimiento excelente";
                        if (puntos >= 98) {
                            registroclasificacion += " (Rendimiento extremo y excepcional)";
                        }
                    }
                    System.out.println("Clasificación: " + registroclasificacion + "\nEstado: " + estado);
                }

                //Resultados parciales del estudiante
                prom_parcial = (float) sumaparcial / 10;
                System.out.printf("%nResumen estudiante #%d%nTotal parcial: %d puntos%nPromedio parcial: %.2f puntos%n", estudiante, sumaparcial, prom_parcial);
            }

            //Calculo y clasificacion final
            prom_general = (float) sumageneral / totalValido;

            if (prom_general <= 50) {
                if (valor_mayor >= 95) {
                    clasificacionfinal = "RENDIMIENTO DESIGUAL CON DESTACADOS";
                } else {
                    clasificacionfinal = "RENDIMIENTO BAJO";
                }
            } else {
                if (prom_general > 80) {
                    clasificacionfinal = "RENDIMIENTO SOBRESALIENTE";
                } else {
                    clasificacionfinal = "RENDIMIENTO ADECUADO";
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
            System.out.print("\n¿Desea realizar otro análisis de estudiantes? (Ingrese Si o No): ");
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