package Ejercicios20;
import java.util.Scanner;
//Administración de torneos deportivos

public class Ejer_55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        String registroclasificacion = "";
        String clasificacionfinal = "";
        int cant_participantes = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int Valor_mayor = -1;
        int Valor_menor = 501;
        int puntos = 0;
        int registro = 0;
        int participante = 0;
        float sumageneral = 0.0f;
        float sumaparcial = 0.0f;
        float prom_parcial = 0.0f;
        float prom_general = 0.0f;

        do {
            System.out.println("SISTEMA DE ADMINISTRACIÓN DE TORNEOS DEPORTIVOS");
            System.out.println("Ingrese la cantidad de participantes");
            cant_participantes = sc.nextInt();

            //Limite de participantes
            while (cant_participantes <= 0) {
                System.out.println("Error por favor ingrese un numero valido mayor a 0");
                cant_participantes = sc.nextInt();
            }

            //Participantes
            for (participante = 1; participante <= cant_participantes; participante++){
                System.out.println("Procesando participante #"+participante+" de: "+cant_participantes);
                
                //Limite de registro
                for (registro = 1; registro <= 8; registro++){
                    System.out.println("Ingrese registro de puntos: "+registro+" entre 0 - 500.");
                    puntos = sc.nextInt();

                    //Validacion de datos
                    while (puntos < 0 || puntos > 500) {
                        totalRechazado++;
                        System.out.println("Registro no valido. Los puntos deben estar en el rango (0 - 500)");
                        System.out.print("Ingrese nuevamente el registro "+registro+": ");
                        puntos = sc.nextInt();
                    }
                    totalValido++;
                    sumaparcial += puntos;
                    sumageneral += puntos;

                    //identificacion de valores extremos
                    if (puntos > Valor_mayor) {
                        Valor_mayor = puntos;
                    }
                    if (puntos < Valor_menor) {
                        Valor_menor = puntos;
                    }

                    //Clasificacion del registro de decisiones
                    if (puntos <= 20) {
                        registroclasificacion = "Desempeño minimo.";
                        if (puntos<= 150) {
                            registroclasificacion = "Desempeño bajo";
                        }
                    } else if (puntos <= 300){
                        registroclasificacion = "Desempeño promedio";
                        if (puntos <= 350){
                            registroclasificacion = "Desempeño medio";
                        } 
                    } else {
                            registroclasificacion = "Desempeño alto"; 
                        if (puntos <= 450) {
                            registroclasificacion = "Desempeño excepcional";
                        }    
                    }
                    System.out.println("Clasificacion: "+registroclasificacion);
                }
                //Resultado parcial de un estudiante
                prom_parcial = sumaparcial/8;
                System.out.printf("Resumen Participante #%d \nTotal parcial: %.2f puntos \nPromedio parcial: %.2f puntos%n", participante, sumaparcial, prom_parcial);
            }

            //Calculo y clasificacion final
            prom_general = sumageneral/totalValido;

            if (prom_general <= 250) {
                if (Valor_mayor >= 450) {
                    clasificacionfinal = "DESTACADOS AISLADOS";
                } else {
                    clasificacionfinal = "RENDIMIENTO REGULAR";
                }
            } else {
                if (prom_general > 375) {
                    clasificacionfinal = "RENDIMIENTO EXCEPCIONAL";
                } else {
                    clasificacionfinal = "RENDIMIENTO ALTO";
                }
            }

            //Resumen de los datos
            System.out.println("\nINFORME GENERAL");
            System.out.printf("%nTotal de puntos procesados : %.2f puntos%n", sumageneral);
            System.out.println("Cantidad registros válidos : " + totalValido);
            System.out.println("Cantidad registros rechazados : " + totalRechazado);
            System.out.printf("Promedio general : %.2f puntos%n", prom_general);
            System.out.println("Mayor valor registrado : " + Valor_mayor + " puntos");
            System.out.println("Menor valor registrado : " + Valor_menor + " puntos");
            System.out.println("Clasificación final : " + clasificacionfinal);

            //Proceso para repetir
            System.out.print("\n¿Desea realizar de nuevo el proceso? (Ingrese Si o No): ");
            repetir = sc.next();
            while (!repetir.equalsIgnoreCase("Si") && !repetir.equalsIgnoreCase("No")) {
                System.out.println("Ingrese una palabra valida");
            }
        } while (repetir.equalsIgnoreCase("Si"));
        System.out.println("Programa finalizado");
        sc.close();
    }
}