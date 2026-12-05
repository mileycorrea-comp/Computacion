package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de reservaciones hoteleras

public class Ejer_dif_506 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clase = "";
        String nivel = "";
        String temporada = "";
        String claseFinal = "";
        int opcion = 0;
        int cantGrupos = 0;
        int grupo = 0;
        int registro = 0;
        int noches = 0;
        int limite = 0;
        int sumaGrupo = 0;
        int mayorGrupo = 0;
        int menorGrupo = 31;
        int prolongadasGrupo = 0;
        int extremosGrupo = 0;
        int rechazadosGrupo = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int sumaGeneral = 0;
        int mayorGeneral = 0;
        int menorGeneral = 31;
        int grupoMayor = 0;
        int registroMayor = 0;
        int grupoMenor = 0;
        int registroMenor = 0;
        int prolongadasGeneral = 0;
        int extremosGeneral = 0;
        int grupoMas = 0;
        int sumaMas = 0;
        int grupoMenos = 0;
        int sumaMenos = 241;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE RESERVACIONES HOTELERAS");
            System.out.println("1. Registrar datos en una nueva ejecución");
            System.out.println("2. Consultar nuevamente el informe general");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción de 1 a 3: ");
            opcion = sc.nextInt();

            while (opcion < 1 || opcion > 3) {
                System.out.print("Opción inválida, seleccione una opción de 1 a 3: ");
                opcion = sc.nextInt();
            }

            switch (opcion) {
            case 1:
                System.out.print("Ingrese la cantidad de grupos de huéspedes: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);

                    //El grupo 1 es el de huéspedes frecuentes con límite de estadía extendida
                    if (grupo == 1) {
                        limite = 10;
                    } else {
                        limite = 14;
                    }

                    //8 registros por grupo
                    for (registro = 1; registro <= 8; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", noches de 1 a 30: ");
                        noches = sc.nextInt();

                        //controla que el dato sea válido
                        while (noches < 1 || noches > 30) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor "+noches+" debe estar entre 1 y 30. Ingrese nuevamente: ");
                            noches = sc.nextInt();
                        }
                        totalValido++;
                        sumaGrupo += noches;
                        sumaGeneral += noches;

                        //Valores extremos del grupo
                        if (noches > mayorGrupo) {
                            mayorGrupo = noches;
                        }
                        if (noches < menorGrupo) {
                            menorGrupo = noches;
                        }

                        //Valores extremos generales con su posición
                        if (noches > mayorGeneral) {
                            mayorGeneral = noches;
                            grupoMayor = grupo;
                            registroMayor = registro;
                        }
                        if (noches < menorGeneral) {
                            menorGeneral = noches;
                            grupoMenor = grupo;
                            registroMenor = registro;
                        }

                        //Condiciones para avisos de limites
                        if (noches == 1) {
                            System.out.println("Aviso: la reserva está en el límite mínimo permitido.");
                        }
                        if (noches == 30) {
                            System.out.println("Advertencia: la reserva está en el límite máximo permitido.");
                        }

                        //Condiciones para descuentos y segun la temporada de gente +-
                        if (noches >= 15) {
                            nivel = "aplica descuento por larga estadía";
                        } else {
                            nivel = "sin descuento";
                        }
                        if (registro <= 4) {
                            temporada = "temporada baja";
                        } else {
                            temporada = "temporada alta";
                        }

                        //Condición para la estancia del huesped
                        if (noches <= 2) {
                            clase = "ESTANCIA CORTA";
                        } else if (noches <= 7) {
                            clase = "ESTANCIA ESTÁNDAR";
                        } else if (noches <= limite) {
                            clase = "ESTANCIA EXTENDIDA";
                            if (noches >= limite - 2) {
                                clase = clase+" cercana a estadía prolongada";
                            }
                        } else {
                            clase = "ESTANCIA PROLONGADA";
                            prolongadasGrupo++;
                            prolongadasGeneral++;
                            if (noches >= 28) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase+" extrema, estadía mensual";
                            } else {
                                clase = clase+" con alerta";
                            }
                        }
                        System.out.println("Resultado: "+clase+", "+nivel+", "+temporada+".");
                    }

                    //Comparación entre grupos
                    if (sumaGrupo > sumaMas) {
                        sumaMas = sumaGrupo;
                        grupoMas = grupo;
                    }
                    if (sumaGrupo < sumaMenos) {
                        sumaMenos = sumaGrupo;
                        grupoMenos = grupo;
                    }

                    //Informe parcial del grupo
                    promedio = sumaGrupo / 8.0f;
                    System.out.println("\nInforme parcial del grupo "+grupo);
                    System.out.println("Total de noches: "+sumaGrupo);
                    System.out.printf("Promedio del grupo: %.2f noches%n", promedio);
                    System.out.println("Mayor valor: "+mayorGrupo+" noches");
                    System.out.println("Menor valor: "+menorGrupo+" noches");
                    System.out.println("Registros de estadía prolongada: "+prolongadasGrupo);
                    System.out.println("Registros extremos de 28 noches o más: "+extremosGrupo);
                    System.out.println("Registros rechazados: "+rechazadosGrupo);
                }
                //Sin break para después de registrar los datos se vean en el informe general del caso 2

            case 2:
                if (cantGrupos == 0) {
                    System.out.println("Todavía no hay datos registrados, use primero la opción 1.");
                } else {
                    //Se evita la división entre cero
                    if (totalValido > 0) {
                        promedio = (float) sumaGeneral / totalValido;
                    } else {
                        promedio = 0;
                    }

                    if (promedio <= 10) {
                        if (mayorGeneral >= 28) {
                            claseFinal = "PICOS DE ESTADÍAS LARGAS";
                        } else {
                            claseFinal = "OCUPACIÓN BAJA ESTABLE";
                        }
                    } else {
                        if (promedio > 20) {
                            claseFinal = "OCUPACIÓN PROLONGADA GENERAL";
                        } else {
                            claseFinal = "OCUPACIÓN ALTA";
                        }
                    }

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Grupos procesados: "+cantGrupos);
                    System.out.println("Total de noches procesadas: "+sumaGeneral);
                    System.out.println("Cantidad de registros válidos: "+totalValido);
                    System.out.println("Cantidad de registros rechazados: "+totalRechazado);
                    System.out.printf("Promedio general: %.2f noches%n", promedio);
                    System.out.println("Mayor valor: "+mayorGeneral+" noches en el grupo "+grupoMayor+", registro "+registroMayor);
                    System.out.println("Menor valor: "+menorGeneral+" noches en el grupo "+grupoMenor+", registro "+registroMenor);

                    if (totalValido > 0) {
                        System.out.printf("Porcentaje de registros rechazados: %.2f%%%n", totalRechazado * 100.0f / (totalValido + totalRechazado));
                        System.out.printf("Porcentaje de estadías prolongadas: %.2f%%%n", prolongadasGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo la mayor ocupación con %d noches, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo la menor ocupación con %d noches, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
                    }
                    System.out.println("La diferencia entre ambos grupos es de "+(sumaMas - sumaMenos)+" noches.");
                }
                break;

            case 3:
            }
        } while (opcion != 3);

        System.out.println("Programa finalizado");
        sc.close();
    }
}