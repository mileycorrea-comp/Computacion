package Ejercicios20;
import java.util.Scanner;

//Sistema de reservaciones hoteleras

public class Ejer_56 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        String registroclasificacion = "";
        String descuento = "";
        String clasificacionfinal = "";
        int cant_huespedes = 0;
        int huesped = 0;
        int registro = 0;
        int noches = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int valor_mayor = 0;
        int valor_menor = 31;
        int sumaparcial = 0;
        int sumageneral = 0;
        float prom_parcial = 0.0f;
        float prom_general = 0.0f;

        //repite todo el proceso
        do {
            System.out.println("SISTEMA DE RESERVACIONES HOTELERAS");

            //Se reinician los acumuladores en cada repeticion
            sumageneral = 0;
            totalValido = 0;
            totalRechazado = 0;
            valor_mayor = 0;
            valor_menor = 31;

            System.out.print("Ingrese la cantidad de huéspedes: ");
            cant_huespedes = sc.nextInt();

            //Validacion de la cantidad de huespedes
            while (cant_huespedes <= 0) {
                System.out.print("Error, ingrese una cantidad válida (mayor a 0): ");
                cant_huespedes = sc.nextInt();
            }

            //recorre los huespedes
            for (huesped = 1; huesped <= cant_huespedes; huesped++) {
                System.out.println("\nProcesando huésped #"+huesped+" de "+cant_huespedes);
                sumaparcial = 0;

                //8 registros por huesped
                for (registro = 1; registro <= 8; registro++) {
                    System.out.print("Registro "+registro+" (noches reservadas, 1 a 30): ");
                    noches = sc.nextInt();

                    //controla que el dato sea valido
                    while (noches < 1 || noches > 30) {
                        totalRechazado++;
                        System.out.println("Registro inválido ("+noches+" noches). Debe estar entre 1 y 30.");
                        System.out.print("Ingrese nuevamente el registro "+registro+": ");
                        noches = sc.nextInt();
                    }

                    totalValido++;
                    sumaparcial += noches;
                    sumageneral += noches;

                    //Identificacion de valores extremos
                    if (noches > valor_mayor) {
                        valor_mayor = noches;
                    }
                    if (noches < valor_menor) {
                        valor_menor = noches;
                    }

                    //Condicion simple
                    if (noches == 30) {
                        System.out.println("Aviso: reserva en el límite máximo permitido.");
                    }

                    //Condicion doble
                    if (noches >= 15) {
                        descuento = "Aplica descuento por larga estadía";
                    } else {
                        descuento = "Sin descuento";
                    }

                    //Condicion multiple con decisiones anidadas
                    if (noches <= 2) {
                        registroclasificacion = "Estancia corta";
                        if (noches == 1) {
                            registroclasificacion += " (Reserva mínima de 1 noche)";
                        }
                    } else if (noches <= 7) {
                        registroclasificacion = "Estancia estándar";
                    } else if (noches <= 14) {
                        registroclasificacion = "Estancia extendida";
                        if (noches >= 12) {
                            registroclasificacion += " (Cercana a estadía prolongada)";
                        }
                    } else {
                        registroclasificacion = "Estancia prolongada";
                        if (noches >= 28) {
                            registroclasificacion += " (Extremo de estadía mensual)";
                        }
                    }
                    System.out.println("Clasificación: "+registroclasificacion+" con "+descuento);
                }

                //Resultados parciales del huesped
                prom_parcial = (float) sumaparcial / 8;
                System.out.printf("%nResumen huésped #%d%nTotal parcial: %d noches%nPromedio parcial: %.2f noches%n", huesped, sumaparcial, prom_parcial);
            }

            //Calculo y clasificacion final
            prom_general = (float) sumageneral / totalValido;

            if (prom_general <= 10) {
                if (valor_mayor >= 28) {
                    clasificacionfinal = "PICOS DE ESTADÍAS LARGAS";
                } else {
                    clasificacionfinal = "OCUPACIÓN BAJA ESTABLE";
                }
            } else {
                if (prom_general > 20) {
                    clasificacionfinal = "OCUPACIÓN PROLONGADA GENERAL";
                } else {
                    clasificacionfinal = "OCUPACIÓN ALTA";
                }
            }

            //Informe final
            System.out.println("\nINFORME GENERAL");
            System.out.println("Total de noches procesadas: "+sumageneral+" noches");
            System.out.println("Cantidad registros válidos: "+totalValido);
            System.out.println("Cantidad registros rechazados: "+totalRechazado);
            System.out.printf("Promedio general: %.2f noches%n", prom_general);
            System.out.println("Mayor valor registrado: "+valor_mayor+" noches");
            System.out.println("Menor valor registrado: "+valor_menor+" noches");
            System.out.println("Clasificación final: "+clasificacionfinal);

            //Repetir el proceso
            System.out.print("\n¿Desea realizar otro análisis de huéspedes? (Ingrese Si o No): ");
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