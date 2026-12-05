package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de administración de una academia

public class Ejer_dif_509 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clase = "";
        String nivel = "";
        String etapa = "";
        String claseFinal = "";
        int opcion = 0;
        int cantGrupos = 0;
        int grupo = 0;
        int registro = 0;
        int puntos = 0;
        int limite = 0;
        int sumaGrupo = 0;
        int mayorGrupo = -1;
        int menorGrupo = 101;
        int avanzadosGrupo = 0;
        int extremosGrupo = 0;
        int rechazadosGrupo = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int sumaGeneral = 0;
        int mayorGeneral = -1;
        int menorGeneral = 101;
        int grupoMayor = 0;
        int registroMayor = 0;
        int grupoMenor = 0;
        int registroMenor = 0;
        int avanzadosGeneral = 0;
        int extremosGeneral = 0;
        int grupoMas = 0;
        int sumaMas = -1;
        int grupoMenos = 0;
        int sumaMenos = 801;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE ADMINISTRACIÓN DE UNA ACADEMIA");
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
                System.out.print("Ingrese la cantidad de grupos de participantes: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //Para: recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);

                    //El grupo 1 es el de nivel avanzado y tiene un límite de nivel intermedio 
                    if (grupo == 1) {
                        limite = 80;
                    } else {
                        limite = 85;
                    }

                    //8 registros por grupo
                    for (registro = 1; registro <= 8; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", nivel alcanzado de 0 a 100 puntos: ");
                        puntos = sc.nextInt();

                        //controla que el dato sea válido
                        while (puntos < 0 || puntos > 100) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor "+puntos+" debe estar entre 0 y 100. Ingrese nuevamente: ");
                            puntos = sc.nextInt();
                        }
                        totalValido++;
                        sumaGrupo += puntos;
                        sumaGeneral += puntos;

                        //Valores extremos del grupo
                        if (puntos > mayorGrupo) {
                            mayorGrupo = puntos;
                        }
                        if (puntos < menorGrupo) {
                            menorGrupo = puntos;
                        }

                        //Valores extremos generales con su posición
                        if (puntos > mayorGeneral) {
                            mayorGeneral = puntos;
                            grupoMayor = grupo;
                            registroMayor = registro;
                        }
                        if (puntos < menorGeneral) {
                            menorGeneral = puntos;
                            grupoMenor = grupo;
                            registroMenor = registro;
                        }

                        //Condiciones para avisar del limite
                        if (puntos == 0) {
                            System.out.println("Aviso: el participante no obtuvo puntos en este registro.");
                        }
                        if (puntos == 100) {
                            System.out.println("Advertencia: el puntaje está en el límite máximo permitido.");
                        }

                        //Condiciones para saber si aprueba o no y la etapa de evaluacion
                        if (puntos >= 60) {
                            nivel = "aprobado";
                        } else {
                            nivel = "reprobado";
                        }
                        if (registro <= 4) {
                            etapa = "evaluación inicial";
                        } else {
                            etapa = "evaluación final";
                        }

                        //Condición múltiple segun el nivel de puntos
                        if (puntos <= 30) {
                            clase = "NIVEL INICIAL";
                            if (puntos == 0) {
                                clase = clase+" sin avance";
                            }
                        } else if (puntos <= 60) {
                            clase = "NIVEL BÁSICO";
                            if (puntos >= 55) {
                                clase = clase+" cercano a aprobar";
                            }
                        } else if (puntos <= limite) {
                            clase = "NIVEL INTERMEDIO";
                        } else {
                            clase = "NIVEL AVANZADO";
                            avanzadosGrupo++;
                            avanzadosGeneral++;
                            if (puntos >= 95) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase+" extremo, desempeño sobresaliente";
                            } else {
                                clase = clase+" destacado";
                            }
                        }
                        System.out.println("Resultado: "+clase+", "+nivel+", "+etapa+".");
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
                    System.out.println("Total de puntos: "+sumaGrupo);
                    System.out.printf("Promedio del grupo: %.2f puntos%n", promedio);
                    System.out.println("Mayor valor: "+mayorGrupo+" puntos");
                    System.out.println("Menor valor: "+menorGrupo+" puntos");
                    System.out.println("Registros de nivel avanzado: "+avanzadosGrupo);
                    System.out.println("Registros extremos de 95 puntos o más: "+extremosGrupo);
                    System.out.println("Registros rechazados: "+rechazadosGrupo);
                }
                //Sin break para después registrar lo que se muestra el informe general del caso 2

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

                    if (promedio <= 50) {
                        if (mayorGeneral >= 95) {
                            claseFinal = "PROGRESO DESIGUAL CON DESTACADOS";
                        } else {
                            claseFinal = "PROGRESO BAJO";
                        }
                    } else {
                        if (promedio > 80) {
                            claseFinal = "PROGRESO SOBRESALIENTE";
                        } else {
                            claseFinal = "PROGRESO ADECUADO";
                        }
                    }

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Grupos procesados: "+cantGrupos);
                    System.out.println("Total de puntos procesados: "+sumaGeneral);
                    System.out.println("Cantidad de registros válidos: "+totalValido);
                    System.out.println("Cantidad de registros rechazados: "+totalRechazado);
                    System.out.printf("Promedio general: %.2f puntos%n", promedio);
                    System.out.println("Mayor valor: "+mayorGeneral+" puntos en el grupo "+grupoMayor+", registro "+registroMayor);
                    System.out.println("Menor valor: "+menorGeneral+" puntos en el grupo "+grupoMenor+", registro "+registroMenor);

                    if (totalValido > 0) {
                        System.out.printf("Porcentaje de registros rechazados: %.2f%%%n", totalRechazado * 100.0f / (totalValido + totalRechazado));
                        System.out.printf("Porcentaje de registros de nivel avanzado: %.2f%%%n", avanzadosGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo el mayor progreso con %d puntos, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo el menor progreso con %d puntos, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
                    }
                    System.out.println("La diferencia entre ambos grupos es de "+(sumaMas - sumaMenos)+" puntos.");
                }
                break;

            case 3:
            }
        } while (opcion != 3);

        System.out.println("Programa finalizado");
        sc.close();
    }
}