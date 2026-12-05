package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de sistema hospitalario

public class Ejer_dif_504 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clase = "";
        String nivel = "";
        String turno = "";
        String claseFinal = "";
        int opcion = 0;
        int cantGrupos = 0;
        int grupo = 0;
        int registro = 0;
        int prioridad = 0;
        int limite = 0;
        int sumaGrupo = 0;
        int mayorGrupo = 0;
        int menorGrupo = 101;
        int criticosGrupo = 0;
        int extremosGrupo = 0;
        int rechazadosGrupo = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int sumaGeneral = 0;
        int mayorGeneral = 0;
        int menorGeneral = 101;
        int grupoMayor = 0;
        int registroMayor = 0;
        int grupoMenor = 0;
        int registroMenor = 0;
        int criticosGeneral = 0;
        int extremosGeneral = 0;
        int grupoMas = 0;
        int sumaMas = 0;
        int grupoMenos = 0;
        int sumaMenos = 801;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE SISTEMA HOSPITALARIO");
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
                System.out.print("Ingrese la cantidad de grupos de pacientes: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);

                    //El grupo 1 es el de urgencias con limite
                    if (grupo == 1) {
                        limite = 80;
                    } else {
                        limite = 90;
                    }

                    //8 registros por grupo
                    for (registro = 1; registro <= 8; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", prioridad de 1 a 100 puntos: ");
                        prioridad = sc.nextInt();

                        //controla que el dato sea válido
                        while (prioridad < 1 || prioridad > 100) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor "+prioridad+" debe estar entre 1 y 100. \nIngrese nuevamente: ");
                            prioridad = sc.nextInt();
                        }

                        totalValido++;
                        sumaGrupo += prioridad;
                        sumaGeneral += prioridad;

                        //Valores extremos del grupo
                        if (prioridad > mayorGrupo) {
                            mayorGrupo = prioridad;
                        }
                        if (prioridad < menorGrupo) {
                            menorGrupo = prioridad;
                        }

                        //Valores extremos con su posición
                        if (prioridad > mayorGeneral) {
                            mayorGeneral = prioridad;
                            grupoMayor = grupo;
                            registroMayor = registro;
                        }
                        if (prioridad < menorGeneral) {
                            menorGeneral = prioridad;
                            grupoMenor = grupo;
                            registroMenor = registro;
                        }

                        //Condición simple
                        if (prioridad == 100) {
                            System.out.println("Aviso: la prioridad está en el límite máximo permitido.");
                        }

                        //Condiciones de prioridad y de turno de dia o noche
                        if (prioridad >= 60) {
                            nivel = "atención prioritaria";
                        } else {
                            nivel = "atención programada";
                        }
                        if (registro <= 4) {
                            turno = "turno diurno";
                        } else {
                            turno = "turno nocturno";
                        }

                        //Condición según la prioridad 
                        if (prioridad <= 10) {
                            clase = "CONTROL DE RUTINA";
                        } else if (prioridad <= 30) {
                            clase = "PRIORIDAD BAJA";
                        } else if (prioridad <= 60) {
                            clase = "PRIORIDAD MEDIA";
                        } else if (prioridad <= limite) {
                            clase = "PRIORIDAD ALTA";
                            if (prioridad >= limite - 5) {
                                clase = clase + " cercana al límite crítico";
                            }
                        } else {
                            clase = "ESTADO CRÍTICO";
                            criticosGrupo++;
                            criticosGeneral++;
                            if (prioridad >= 95) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase + " extremo, dar atención inmediata";
                            } else {
                                clase = clase + " con alerta";
                            }
                        }
                        System.out.println("Resultado: "+clase+", "+nivel+", "+turno);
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
                    System.out.println("Registros críticos: "+criticosGrupo);
                    System.out.println("Registros extremos de 95 puntos o más: "+extremosGrupo);
                    System.out.println("Registros rechazados: "+rechazadosGrupo);
                }
                //Sin break para después de registrar mostrar el informe general si hay caso 2

            case 2:
                if (cantGrupos == 0) {
                    //Esto porque no se puede hacer nada si no hay datos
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
                            claseFinal = "PICOS CRÍTICOS";
                        } else {
                            claseFinal = "ATENCIÓN ESTABLE";
                        }
                    } else {
                        if (promedio > 75) {
                            claseFinal = "SATURACIÓN GENERAL";
                        } else {
                            claseFinal = "ALTA PRIORIDAD";
                        }
                    }
                    //Informe general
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
                        System.out.printf("Porcentaje de registros críticos: %.2f%%%n", criticosGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: " + claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo la mayor carga con %d puntos, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo la menor carga con %d puntos, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
                    }
                    System.out.println("La diferencia entre ambos grupos es de " + (sumaMas - sumaMenos) + " puntos.");
                }
                break;
            case 3:
            }
        } while (opcion != 3);
        System.out.println("Programa finalizado");
        sc.close();
    }
}