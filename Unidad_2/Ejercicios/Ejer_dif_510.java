package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de distribución logística

public class Ejer_dif_510 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clase = "";
        String nivel = "";
        String ruta = "";
        String claseFinal = "";
        int opcion = 0;
        int cantGrupos = 0;
        int grupo = 0;
        int registro = 0;
        int paquetes = 0;
        int limite = 0;
        int sumaGrupo = 0;
        int mayorGrupo = -1;
        int menorGrupo = 501;
        int sobresalientesGrupo = 0;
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
        int sobresalientesGeneral = 0;
        int extremosGeneral = 0;
        int grupoMas = 0;
        int sumaMas = -1;
        int grupoMenos = 0;
        int sumaMenos = 4001;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE DISTRIBUCIÓN LOGÍSTICA");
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
                System.out.print("Ingrese la cantidad de grupos de repartidores: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);

                    //El grupo 1 es el de rutas urbanas y tiene un límite de entregas altas
                    if (grupo == 1) {
                        limite = 350;
                    } else {
                        limite = 400;
                    }

                    //8 registros por grupo
                    for (registro = 1; registro <= 8; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", entregas de 0 a 500 paquetes: ");
                        paquetes = sc.nextInt();

                        //controla que el dato sea válido
                        while (paquetes < 0 || paquetes > 500) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor "+paquetes+" debe estar entre 0 y 500. Ingrese nuevamente: ");
                            paquetes = sc.nextInt();
                        }

                        totalValido++;
                        sumaGrupo += paquetes;
                        sumaGeneral += paquetes;

                        //Valores extremos del grupo
                        if (paquetes > mayorGrupo) {
                            mayorGrupo = paquetes;
                        }
                        if (paquetes < menorGrupo) {
                            menorGrupo = paquetes;
                        }
                        //Valores extremos generales con su posición
                        if (paquetes > mayorGeneral) {
                            mayorGeneral = paquetes;
                            grupoMayor = grupo;
                            registroMayor = registro;
                        }
                        if (paquetes < menorGeneral) {
                            menorGeneral = paquetes;
                            grupoMenor = grupo;
                            registroMenor = registro;
                        }

                        //Condiciones para avisar los limites de entrega
                        if (paquetes == 0) {
                            System.out.println("Aviso: el repartidor no realizó entregas en este registro.");
                        }
                        if (paquetes == 500) {
                            System.out.println("Advertencia: las entregas están en el límite máximo permitido.");
                        }

                        //Condiciones de las metas de entregas y las rutas del día o tarde
                        if (paquetes >= 300) {
                            nivel = "cumple la meta de entregas";
                        } else {
                            nivel = "no cumple la meta de entregas";
                        }
                        if (registro <= 4) {
                            ruta = "ruta de la mañana";
                        } else {
                            ruta = "ruta de la tarde";
                        }

                        //Condición segun las entregas
                        if (paquetes <= 100) {
                            clase = "ENTREGAS BAJAS";
                            if (paquetes == 0) {
                                clase = clase+" sin entregas";
                            }
                        } else if (paquetes <= 250) {
                            clase = "ENTREGAS MODERADAS";
                            if (paquetes >= 225) {
                                clase = clase+" cercanas a entregas altas";
                            }
                        } else if (paquetes <= limite) {
                            clase = "ENTREGAS ALTAS";
                        } else {
                            clase = "ENTREGAS SOBRESALIENTES";
                            sobresalientesGrupo++;
                            sobresalientesGeneral++;
                            if (paquetes >= 475) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase+" extremas, rendimiento excepcional";
                            } else {
                                clase = clase+" destacadas";
                            }
                        }
                        System.out.println("Resultado: "+clase+", "+nivel+", "+ruta+".");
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
                    System.out.println("Total de paquetes: "+sumaGrupo);
                    System.out.printf("Promedio del grupo: %.2f paquetes%n", promedio);
                    System.out.println("Mayor valor: "+mayorGrupo+" paquetes");
                    System.out.println("Menor valor: "+menorGrupo+" paquetes");
                    System.out.println("Registros sobresalientes: "+sobresalientesGrupo);
                    System.out.println("Registros extremos de 475 paquetes o más: "+extremosGrupo);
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

                    if (promedio <= 150) {
                        if (mayorGeneral >= 475) {
                            claseFinal = "RENDIMIENTO DESIGUAL CON DESTACADOS";
                        } else {
                            claseFinal = "CUMPLIMIENTO BAJO";
                        }
                    } else {
                        if (promedio > 350) {
                            claseFinal = "CUMPLIMIENTO SOBRESALIENTE";
                        } else {
                            claseFinal = "CUMPLIMIENTO ADECUADO";
                        }
                    }

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Grupos procesados: "+cantGrupos);
                    System.out.println("Total de paquetes procesados: "+sumaGeneral);
                    System.out.println("Cantidad de registros válidos: "+totalValido);
                    System.out.println("Cantidad de registros rechazados: "+totalRechazado);
                    System.out.printf("Promedio general: %.2f paquetes%n", promedio);
                    System.out.println("Mayor valor: "+mayorGeneral+" paquetes en el grupo "+grupoMayor+", registro "+registroMayor);
                    System.out.println("Menor valor: "+menorGeneral+" paquetes en el grupo "+grupoMenor+", registro "+registroMenor);

                    if (totalValido > 0) {
                        System.out.printf("Porcentaje de registros rechazados: %.2f%%%n", totalRechazado * 100.0f / (totalValido + totalRechazado));
                        System.out.printf("Porcentaje de registros sobresalientes: %.2f%%%n", sobresalientesGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo el mayor cumplimiento con %d paquetes, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo el menor cumplimiento con %d paquetes, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
                    }
                    System.out.println("La diferencia entre ambos grupos es de "+(sumaMas - sumaMenos)+" paquetes.");
                }
                break;

            case 3:
            }
        } while (opcion != 3);

        System.out.println("Programa finalizado");
        sc.close();
    }
}