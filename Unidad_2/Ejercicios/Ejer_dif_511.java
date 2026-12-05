package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de calificaciones académicas

public class Ejer_dif_511 {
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
        int excelentesGrupo = 0;
        int extremosGrupo = 0;
        int enLimiteGrupo = 0;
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
        int excelentesGeneral = 0;
        int extremosGeneral = 0;
        int enLimiteGeneral = 0;
        int grupoMas = 0;
        int sumaMas = -1;
        int grupoMenos = 0;
        int sumaMenos = 1001;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE CALIFICACIONES ACADÉMICAS");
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
                System.out.print("Ingrese la cantidad de grupos de estudiantes: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);

                    //El grupo 1 es el de honor y tiene un límite de rendimiento bueno 
                    if (grupo == 1) {
                        limite = 85;
                    } else {
                        limite = 90;
                    }

                    //10 registros por grupo
                    for (registro = 1; registro <= 10; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", promedio de 0 a 100 puntos: ");
                        puntos = sc.nextInt();

                        //control de límites permitidos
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

                        //Condiciones para avisar los límites
                        if (puntos == 0) {
                            enLimiteGrupo++;
                            enLimiteGeneral++;
                            System.out.println("Aviso: el promedio está en el límite mínimo permitido.");
                        }
                        if (puntos == 100) {
                            enLimiteGrupo++;
                            enLimiteGeneral++;
                            System.out.println("Advertencia: el promedio está en el límite máximo permitido.");
                        }

                        //Condiciones para saber si aprobo o no y en que parcial(etapa)
                        if (puntos >= 70) {
                            nivel = "aprobado";
                        } else {
                            nivel = "reprobado";
                        }
                        if (registro <= 5) {
                            etapa = "primer parcial";
                        } else {
                            etapa = "segundo parcial";
                        }
                        //Condición segun el rendimiento
                        if (puntos <= 40) {
                            clase = "RENDIMIENTO DEFICIENTE";
                            if (puntos == 0) {
                                clase = clase+" sin puntaje";
                            }
                        } else if (puntos <= 70) {
                            clase = "RENDIMIENTO REGULAR";
                            if (puntos >= 65) {
                                clase = clase+" cercano a aprobar";
                            }
                        } else if (puntos <= limite) {
                            clase = "RENDIMIENTO BUENO";
                        } else {
                            clase = "RENDIMIENTO EXCELENTE";
                            excelentesGrupo++;
                            excelentesGeneral++;
                            if (puntos >= 98) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase+" extremo, desempeño excepcional";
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
                    promedio = sumaGrupo / 10.0f;
                    System.out.println("\nInforme parcial del grupo "+grupo);
                    System.out.println("Total de puntos: "+sumaGrupo);
                    System.out.printf("Promedio del grupo: %.2f puntos%n", promedio);
                    System.out.println("Mayor valor: "+mayorGrupo+" puntos");
                    System.out.println("Menor valor: "+menorGrupo+" puntos");
                    System.out.println("Registros excelentes: "+excelentesGrupo);
                    System.out.println("Registros extremos de 98 puntos o más: "+extremosGrupo);
                    System.out.println("Registros justo en los límites permitidos: "+enLimiteGrupo);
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
                            claseFinal = "RENDIMIENTO DESIGUAL CON DESTACADOS";
                        } else {
                            claseFinal = "RENDIMIENTO BAJO";
                        }
                    } else {
                        if (promedio > 80) {
                            claseFinal = "RENDIMIENTO SOBRESALIENTE";
                        } else {
                            claseFinal = "RENDIMIENTO ADECUADO";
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
                    System.out.println("Registros justo en los límites permitidos: "+enLimiteGeneral);

                    if (totalValido > 0) {
                        System.out.printf("Porcentaje de registros rechazados: %.2f%%%n", totalRechazado * 100.0f / (totalValido + totalRechazado));
                        System.out.printf("Porcentaje de registros excelentes: %.2f%%%n", excelentesGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo el mayor rendimiento con %d puntos, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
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