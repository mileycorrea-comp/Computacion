package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de administración de torneos deportivos

public class Ejer_dif_505 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clase = "";
        String nivel = "";
        String ronda = "";
        String claseFinal = "";
        int opcion = 0;
        int cantGrupos = 0;
        int grupo = 0;
        int registro = 0;
        int puntos = 0;
        int limite = 0;
        int sumaGrupo = 0;
        int mayorGrupo = -1;
        int menorGrupo = 501;
        int destacadosGrupo = 0;
        int extremosGrupo = 0;
        int rechazadosGrupo = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int sumaGeneral = 0;
        int mayorGeneral = -1;
        int menorGeneral = 501;
        int grupoMayor = 0;
        int registroMayor = 0;
        int grupoMenor = 0;
        int registroMenor = 0;
        int destacadosGeneral = 0;
        int extremosGeneral = 0;
        int grupoMas = 0;
        int sumaMas = -1;
        int grupoMenos = 0;
        int sumaMenos = 4001;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE ADMINISTRACIÓN DE TORNEOS DEPORTIVOS");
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

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);

                    //El grupo 1 es el de finalistas con límite de 50
                    if (grupo == 1) {
                        limite = 400;
                    } else {
                        limite = 450;
                    }

                    //8 registros por grupo
                    for (registro = 1; registro <= 8; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", puntuación de 0 a 500 puntos: ");
                        puntos = sc.nextInt();

                        //controla que el dato sea válido
                        while (puntos < 0 || puntos > 500) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor "+puntos+" debe estar entre 0 y 500. Ingrese nuevamente: ");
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

                        //Valores extremos con su posición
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

                        //Condiciones de avisos para el limite de puntos
                        if (puntos == 0) {
                            System.out.println("Aviso: el participante no obtuvo puntos en este registro.");
                        }
                        if (puntos == 500) {
                            System.out.println("Aviso: la puntuación está en el límite máximo permitido.");
                        }

                        //Condicion de aviso para las rondas y la meta de puntos
                        if (puntos >= 250) {
                            nivel = "supera la meta de puntos";
                        } else {
                            nivel = "no supera la meta de puntos";
                        }
                        if (registro <= 4) {
                            ronda = "ronda inicial";
                        } else {
                            ronda = "ronda final";
                        }

                        //Condición segun el desempeño
                        if (puntos <= 50) {
                            clase = "DESEMPEÑO MÍNIMO";
                        } else if (puntos <= 150) {
                            clase = "DESEMPEÑO BAJO";
                        } else if (puntos <= 300) {
                            clase = "DESEMPEÑO MEDIO";
                        } else if (puntos <= limite) {
                            clase = "DESEMPEÑO ALTO";
                            if (puntos >= limite - 50) {
                                clase = clase +" cercano al nivel excepcional";
                            }
                        } else {
                            clase = "DESEMPEÑO EXCEPCIONAL";
                            destacadosGrupo++;
                            destacadosGeneral++;
                            if (puntos >= 480) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase +" extremo, posible récord";
                            } else {
                                clase = clase +" destacado";
                            }
                        }
                        System.out.println("Resultado: "+clase+", "+nivel+", "+ronda);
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
                    System.out.println("Registros excepcionales: "+destacadosGrupo);
                    System.out.println("Registros extremos de 480 puntos o más: "+extremosGrupo);
                    System.out.println("Registros rechazados: "+rechazadosGrupo);
                }
                //Sin break para después de registrar se vea el informe general del caso 2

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

                    if (promedio <= 250) {
                        if (mayorGeneral >= 450) {
                            claseFinal = "DESTACADOS AISLADOS";
                        } else {
                            claseFinal = "RENDIMIENTO REGULAR";
                        }
                    } else {
                        if (promedio > 375) {
                            claseFinal = "RENDIMIENTO EXCEPCIONAL";
                        } else {
                            claseFinal = "RENDIMIENTO ALTO";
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
                        System.out.printf("Porcentaje de registros excepcionales: %.2f%%%n", destacadosGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo el mejor rendimiento con %d puntos, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo el menor rendimiento con %d puntos, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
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