package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de control de asistencia

public class Ejer_dif_507 {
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
        int horas = 0;
        int limite = 0;
        int sumaGrupo = 0;
        int mayorGrupo = 0;
        int menorGrupo = 0;
        int extrasGrupo = 0;
        int extremosGrupo = 0;
        int rechazadosGrupo = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int sumaGeneral = 0;
        int mayorGeneral = -1;
        int menorGeneral = 241;
        int grupoMayor = 0;
        int registroMayor = 0;
        int grupoMenor = 0;
        int registroMenor = 0;
        int extrasGeneral = 0;
        int extremosGeneral = 0;
        int grupoMas = 0;
        int sumaMas = -1;
        int grupoMenos = 0;
        int sumaMenos = 1921;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE CONTROL DE ASISTENCIA");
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
                System.out.print("Ingrese la cantidad de grupos de trabajadores: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);
                    sumaGrupo = 0;
                    mayorGrupo = -1;
                    menorGrupo = 241;
                    extrasGrupo = 0;
                    extremosGrupo = 0;
                    rechazadosGrupo = 0;

                    //El grupo 1 es el de personal por turnos y tiene un límite de jornada
                    if (grupo == 1) {
                        limite = 160;
                    } else {
                        limite = 180;
                    }

                    //8 registros por grupo
                    for (registro = 1; registro <= 8; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", horas trabajadas de 0 a 240: ");
                        horas = sc.nextInt();

                        //controla que el dato sea válido
                        while (horas < 0 || horas > 240) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor "+horas+" debe estar entre 0 y 240. Ingrese nuevamente: ");
                            horas = sc.nextInt();
                        }
                        totalValido++;
                        sumaGrupo += horas;
                        sumaGeneral += horas;

                        //Valores extremos del grupo
                        if (horas > mayorGrupo) {
                            mayorGrupo = horas;
                        }
                        if (horas < menorGrupo) {
                            menorGrupo = horas;
                        }

                        //Valores extremos generales con su posición
                        if (horas > mayorGeneral) {
                            mayorGeneral = horas;
                            grupoMayor = grupo;
                            registroMayor = registro;
                        }
                        if (horas < menorGeneral) {
                            menorGeneral = horas;
                            grupoMenor = grupo;
                            registroMenor = registro;
                        }

                        //Condiciones para los avisos del limite del trabajador
                        if (horas == 0) {
                            System.out.println("Aviso: el trabajador no registró horas en este registro.");
                        }
                        if (horas == 240) {
                            System.out.println("Advertencia: las horas están en el límite máximo permitido.");
                        }

                        //Condiciones para las jornadas y los turnos de dia o noche
                        if (horas >= 160) {
                            nivel = "cumple la jornada mensual";
                        } else {
                            nivel = "no cumple la jornada mensual";
                        }
                        if (registro <= 4) {
                            turno = "turno diurno";
                        } else {
                            turno = "turno nocturno";
                        }

                        //Condición para la asistencia
                        if (horas <= 40) {
                            clase = "ASISTENCIA MÍNIMA";
                            if (horas == 0) {
                                clase = clase+" con ausencia total";
                            }
                        } else if (horas <= 120) {
                            clase = "ASISTENCIA PARCIAL";
                            if (horas >= 100) {
                                clase = clase+" cercana a jornada completa";
                            }
                        } else if (horas <= limite) {
                            clase = "ASISTENCIA COMPLETA";
                        } else {
                            clase = "ASISTENCIA CON HORAS EXTRA";
                            extrasGrupo++;
                            extrasGeneral++;
                            if (horas >= 220) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase+" extremas, posible sobrecarga laboral";
                            } else {
                                clase = clase+" moderadas";
                            }
                        }
                        System.out.println("Resultado: "+clase+", "+nivel+", "+turno+".");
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
                    System.out.println("Total de horas: "+sumaGrupo);
                    System.out.printf("Promedio del grupo: %.2f horas%n", promedio);
                    System.out.println("Mayor valor: "+mayorGrupo+" horas");
                    System.out.println("Menor valor: "+menorGrupo+" horas");
                    System.out.println("Registros con horas extra: "+extrasGrupo);
                    System.out.println("Registros extremos de 220 horas o más: "+extremosGrupo);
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
                    if (promedio <= 120) {
                        if (mayorGeneral >= 220) {
                            claseFinal = "PICOS DE SOBRECARGA";
                        } else {
                            claseFinal = "ASISTENCIA BAJA";
                        }
                    } else {
                        if (promedio > 180) {
                            claseFinal = "SOBRECARGA GENERAL";
                        } else {
                            claseFinal = "ASISTENCIA ADECUADA";
                        }
                    }

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Grupos procesados: "+cantGrupos);
                    System.out.println("Total de horas procesadas: "+sumaGeneral);
                    System.out.println("Cantidad de registros válidos: "+totalValido);
                    System.out.println("Cantidad de registros rechazados: "+totalRechazado);
                    System.out.printf("Promedio general: %.2f horas%n", promedio);
                    System.out.println("Mayor valor: "+mayorGeneral+" horas en el grupo "+grupoMayor+", registro "+registroMayor);
                    System.out.println("Menor valor: "+menorGeneral+" horas en el grupo "+grupoMenor+", registro "+registroMenor);

                    if (totalValido > 0) {
                        System.out.printf("Porcentaje de registros rechazados: %.2f%%%n", totalRechazado * 100.0f / (totalValido + totalRechazado));
                        System.out.printf("Porcentaje de registros con horas extra: %.2f%%%n", extrasGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo la mayor asistencia con %d horas, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo la menor asistencia con %d horas, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
                    }
                    System.out.println("La diferencia entre ambos grupos es de "+(sumaMas - sumaMenos)+" horas.");
                }
                break;

            case 3:
            }
        } while (opcion != 3);

        System.out.println("Programa finalizado");
        sc.close();
    }
}