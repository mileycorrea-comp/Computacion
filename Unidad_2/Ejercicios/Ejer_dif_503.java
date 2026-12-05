package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de control de consumo eléctrico

public class Ejer_dif_503 {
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
        int consumo = 0;
        int limite = 0;
        int sumaGrupo = 0;
        int mayorGrupo = 0;
        int menorGrupo = 0;
        int criticosGrupo = 0;
        int extremosGrupo = 0;
        int rechazadosGrupo = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int sumaGeneral = 0;
        int mayorGeneral = 0;
        int menorGeneral = 1001;
        int grupoMayor = 0;
        int registroMayor = 0;
        int grupoMenor = 0;
        int registroMenor = 0;
        int criticosGeneral = 0;
        int extremosGeneral = 0;
        int grupoMas = 0;
        int sumaMas = 0;
        int grupoMenos = 0;
        int sumaMenos = 8001;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE CONTROL DE CONSUMO ELÉCTRICO");
            System.out.println("1. Registrar datos en una nueva ejecución");
            System.out.println("2. Consultar nuevamente el informe general");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción de 1 a 3: ");
            opcion = sc.nextInt();

            while (opcion < 1 || opcion > 3) {
                System.out.print("Opción inválida, seleccione una opción de 1 a 3: ");
                opcion = sc.nextInt();
            }

            if (opcion == 1) {
                System.out.print("Ingrese la cantidad de grupos: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo " + grupo + " de " + cantGrupos);
                    sumaGrupo = 0;
                    mayorGrupo = 0;
                    menorGrupo = 1001;
                    criticosGrupo = 0;
                    extremosGrupo = 0;
                    rechazadosGrupo = 0;

                    //El grupo 1 es el principal (primero) y tiene un límite 
                    if (grupo == 1) {
                        limite = 600;
                    } else {
                        limite = 700;
                    }

                    //8 registros por grupo
                    for (registro = 1; registro <= 8; registro++) {
                        System.out.print("Grupo " + grupo + ", registro " + registro + ", consumo de 1 a 1000 kWh: ");
                        consumo = sc.nextInt();

                        //controla que el dato sea válido
                        while (consumo < 1 || consumo > 1000) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor " + consumo + " debe estar entre 1 y 1000. Ingrese nuevamente: ");
                            consumo = sc.nextInt();
                        }

                        totalValido++;
                        sumaGrupo += consumo;
                        sumaGeneral += consumo;

                        //Valores extremos del grupo
                        if (consumo > mayorGrupo) {
                            mayorGrupo = consumo;
                        }
                        if (consumo < menorGrupo) {
                            menorGrupo = consumo;
                        }

                        //Valores extremos generales con su posición
                        if (consumo > mayorGeneral) {
                            mayorGeneral = consumo;
                            grupoMayor = grupo;
                            registroMayor = registro;
                        }
                        if (consumo < menorGeneral) {
                            menorGeneral = consumo;
                            grupoMenor = grupo;
                            registroMenor = registro;
                        }

                        //Aviso del limite
                        if (consumo == 1000) {
                            System.out.println("Aviso: el consumo está en el límite máximo permitido.");
                        }

                        //Condiciones para los consumos y división del turno dia o noche
                        if (consumo >= 500) {
                            nivel = "consumo alto";
                        } else {
                            nivel = "consumo bajo";
                        }
                        if (registro <= 4) {
                            turno = "turno diurno";
                        } else {
                            turno = "turno nocturno";
                        }

                        //Condición para nombrar un limite de alcance
                        if (consumo <= 100) {
                            clase = "MUY BAJO";
                        } else if (consumo <= 300) {
                            clase = "NORMAL";
                        } else if (consumo <= limite) {
                            clase = "ALTO";
                            if (consumo >= limite - 50) {
                                clase = clase + " cercano al límite crítico";
                            }
                        } else {
                            clase = "CRÍTICO";
                            criticosGrupo++;
                            criticosGeneral++;
                            if (consumo >= 900) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase + " extremo";
                            } else {
                                clase = clase + " con alerta";
                            }
                        }
                        System.out.println("Resultado: " + clase + ", " + nivel + ", " + turno + ".");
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
                    System.out.println("Total consumido: "+sumaGrupo+" kWh");
                    System.out.printf("Promedio del grupo: %.2f kWh%n", promedio);
                    System.out.println("Mayor valor: "+mayorGrupo+" kWh");
                    System.out.println("Menor valor: "+menorGrupo+" kWh");
                    System.out.println("Registros críticos: "+criticosGrupo);
                    System.out.println("Registros extremos de 900 kWh o más: "+extremosGrupo);
                    System.out.println("Registros rechazados: "+rechazadosGrupo);
                }
            }

            //Informe general, se muestra al registrar o al consultar
            if (opcion == 1 || opcion == 2) {
                if (cantGrupos == 0) {
                    System.out.println("Todavía no hay datos registrados, use primero la opción 1.");
                } else {
                    //Se evita la división entre cero
                    if (totalValido > 0) {
                        promedio = (float) sumaGeneral / totalValido;
                    } else {
                        promedio = 0;
                    }

                    if (promedio <= 150) {
                        if (mayorGeneral >= 900) {
                            claseFinal = "PICOS CRÍTICOS";
                        } else {
                            claseFinal = "CONSUMO BAJO ESTABLE";
                        }
                    } else {
                        if (promedio > 600) {
                            claseFinal = "SOBRECONSUMO GENERAL";
                        } else {
                            claseFinal = "CONSUMO ADECUADO";
                        }
                    }

                    //Informe de los datos
                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Grupos procesados: "+cantGrupos);
                    System.out.println("Total procesado: "+sumaGeneral+" kWh");
                    System.out.println("Cantidad de registros válidos: "+totalValido);
                    System.out.println("Cantidad de registros rechazados: "+totalRechazado);
                    System.out.printf("Promedio general: %.2f kWh%n", promedio);
                    System.out.println("Mayor valor: "+mayorGeneral+" kWh en el grupo "+grupoMayor+", registro "+registroMayor);
                    System.out.println("Menor valor: "+menorGeneral+" kWh en el grupo "+grupoMenor+", registro "+registroMenor);

                    if (totalValido > 0) {
                        System.out.printf("Porcentaje de registros rechazados: %.2f%%%n", totalRechazado * 100.0f / (totalValido + totalRechazado));
                        System.out.printf("Porcentaje de registros críticos: %.2f%%%n", criticosGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo el mayor consumo con %d kWh, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo el menor consumo con %d kWh, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
                    }
                    System.out.println("La diferencia entre ambos grupos es de "+(sumaMas - sumaMenos)+" kWh.");
                }
            }
        } while (opcion != 3);
        System.out.println("Programa finalizado");
        sc.close();
    }
}