package Ejercicios20;
import java.util.Scanner;

//Sistema hospitalario

public class Ejer_54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir;
        String registroclasificacion = "";
        String clasificacion_final = "";
        int cant_pacientes = 0;
        int paciente = 0;
        int total_valido = 0;
        int total_rechazado = 0;
        int valor_mayor = 0;
        int valor_menor = 101;
        int prioridad = 0;
        int registro = 0;
        float sumaparcial = 0.0f;
        float suma_gen = 0.0f;
        float prome_parcial = 0.0f;
        
        //Repite el proceso
        do {
            System.out.println("REGISTRO DE SISTEMA HOSPITALARIO");
            System.out.println("Ingrese la cantidad de pacientes para procesar:");
            cant_pacientes = sc.nextInt();

            //registra cantidad de pacientes
            while (cant_pacientes <= 0) {
                System.out.print("Error por favor ingrese una cantidad válida (mayor a 0): ");
                cant_pacientes = sc.nextInt();
            }

            //limite de pacientes  
            for (paciente = 1; paciente <= cant_pacientes; paciente++) {
                System.out.println("\nProcesando Paciente #"+paciente+" de "+cant_pacientes);

                //8 registros de prioridad
                for (registro = 1; registro <= 8; registro++) {
                System.out.print("Registro "+registro+" (nivel de prioridad 1 a 100 puntos): ");
                prioridad = sc.nextInt();
                

                    //Limite de Prioridad
                    while (prioridad < 1 || prioridad > 100) {
                    total_rechazado++;
                    System.out.println("Registro inválido, "+prioridad+" puntos). Debe estar entre 1 y 100.");
                    System.out.print("Ingrese nuevamente el registro "+registro+": ");
                    prioridad = sc.nextInt();
                    }
                    total_valido++;
                    sumaparcial += prioridad;
                    suma_gen += prioridad;

                    //Identifica valores extremos
                    if (prioridad > valor_mayor) 
                        valor_mayor = prioridad;
                    if (prioridad < valor_menor)
                        valor_menor = prioridad;



                    if (prioridad <= 10) {
                        registroclasificacion = "Control de rutina";
                    } else if (prioridad <= 30) {
                        registroclasificacion = "Prioridad baja";
                    } else if (prioridad <= 60) {
                        registroclasificacion = "Prioridad media baja. Cercano a urgente";
                    } else if (prioridad <= 70) {
                        registroclasificacion = "Prioridad media";
                    } else {
                        registroclasificacion = "Prioridad alta";
                        if (prioridad >= 90) {
                            registroclasificacion += "ESTADO CRITICO DAR ATENCION INMEDIATA";
                        }
                    } 
                    System.out.println("Clasificacion = "+registroclasificacion);
                }
                //Resultado paciente
                prome_parcial = sumaparcial/8;
                System.out.printf("\nResumen paciente #%d:%nTotal parcial: %.2f puntos \nPromedio paciente: %.2f puntos%n", paciente, sumaparcial, prome_parcial);
            }
            float promedioGeneral = suma_gen / total_valido;
            
            if (promedioGeneral <= 50) {
                if (valor_mayor >= 90) {
                    clasificacion_final = "PICO CRITICO";
                } else {
                    clasificacion_final = "Atencion estable";
                }
            } else {
                if (promedioGeneral > 75) {
                clasificacion_final = "Saturacion general";
                } else {
                clasificacion_final = "ALTA PRIORIDAD";
                }
            }
            
            //Datos finales
            System.out.println("\nINFORME GENERAL");
            System.out.printf("Total de puntos procesados: %.2f puntos%n", suma_gen);
            System.out.println("Cantidad registros validos: "+total_valido);
            System.out.println("Cantidad registros rechazados: "+total_rechazado);
            System.out.printf("Promedio general : %.2f puntos%n", promedioGeneral);
            System.out.println("Mayor valor registrado: "+valor_mayor+" puntos");
            System.out.println("Menor valor registrado: "+valor_menor+" puntos");
            System.out.println("Clasificación final: "+clasificacion_final);

            System.out.print("\n¿Desea realizar otro análisis de pacientes? (Ingrese Si o No): ");
            repetir = sc.next();

            while (!repetir.equalsIgnoreCase("Si") && !repetir.equalsIgnoreCase("No")) {
                System.out.println("Ingrese una palabra valida");
            }
        } while (repetir.equalsIgnoreCase("Si"));
        
        System.out.println("Programa finalizado");
        sc.close();
    }
}