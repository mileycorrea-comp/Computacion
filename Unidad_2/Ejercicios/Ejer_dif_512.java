package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado de control de ventas comerciales

public class Ejer_dif_512 {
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
        int sobresalientesGrupo = 0;
        int extremosGrupo = 0;
        int enLimiteGrupo = 0;
        int rechazadosGrupo = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int grupoMayor = 0;
        int registroMayor = 0;
        int grupoMenor = 0;
        int registroMenor = 0;
        int sobresalientesGeneral = 0;
        int extremosGeneral = 0;
        int enLimiteGeneral = 0;
        int grupoMas = 0;
        int grupoMenos = 0;
        float venta = 0.0f;
        float limite = 0.0f;
        float sumaGrupo = 0.0f;
        float mayorGrupo = 0.0f;
        float menorGrupo = 5001.0f;
        float sumaGeneral = 0.0f;
        float mayorGeneral = 0.0f;
        float menorGeneral = 5001.0f;
        float sumaMas = 0.0f;
        float sumaMenos = 50001.0f;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DE CONTROL DE VENTAS COMERCIALES");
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
                System.out.print("Ingrese la cantidad de grupos de vendedores: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);

                    //El grupo 1 es el de vendedores senior y tiene un límite de ventas altas
                    if (grupo == 1) {
                        limite = 3000;
                    } else {
                        limite = 3500;
                    }

                    //10 registros por grupo
                    for (registro = 1; registro <= 10; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", total vendido de 100 a 5000 dólares: ");
                        venta = sc.nextFloat();

                        //control de límites permitidos
                        while (venta < 100 || venta > 5000) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor "+venta+" debe estar entre 100 y 5000. Ingrese nuevamente: ");
                            venta = sc.nextFloat();
                        }
                        totalValido++;
                        sumaGrupo += venta;
                        sumaGeneral += venta;

                        //Valores extremos del grupo
                        if (venta > mayorGrupo) {
                            mayorGrupo = venta;
                        }
                        if (venta < menorGrupo) {
                            menorGrupo = venta;
                        }
                        //Valores extremos generales con su posición
                        if (venta > mayorGeneral) {
                            mayorGeneral = venta;
                            grupoMayor = grupo;
                            registroMayor = registro;
                        }
                        if (venta < menorGeneral) {
                            menorGeneral = venta;
                            grupoMenor = grupo;
                            registroMenor = registro;
                        }

                        //Condiciones de los avisos en los límites permitidos
                        if (venta == 100) {
                            enLimiteGrupo++;
                            enLimiteGeneral++;
                            System.out.println("Aviso: la venta está en el límite mínimo permitido.");
                        }
                        if (venta == 5000) {
                            enLimiteGrupo++;
                            enLimiteGeneral++;
                            System.out.println("Advertencia: la venta está en el límite máximo permitido.");
                        }

                        //Condiciones para saber si cumple las metas y que mitad del mes va
                        if (venta >= 2000) {
                            nivel = "cumple la meta de ventas";
                        } else {
                            nivel = "no cumple la meta de ventas";
                        }
                        if (registro <= 5) {
                            etapa = "primera mitad del mes";
                        } else {
                            etapa = "segunda mitad del mes";
                        }

                        //Condición que dice las ventas mucho o poco
                        if (venta <= 500) {
                            clase = "VENTAS BAJAS";
                            if (venta == 100) {
                                clase = clase+" en el mínimo permitido";
                            }
                        } else if (venta <= 1500) {
                            clase = "VENTAS MODERADAS";
                            if (venta >= 1300) {
                                clase = clase+" cercanas a ventas altas";
                            }
                        } else if (venta <= limite) {
                            clase = "VENTAS ALTAS";
                        } else {
                            clase = "VENTAS SOBRESALIENTES";
                            sobresalientesGrupo++;
                            sobresalientesGeneral++;
                            if (venta >= 4800) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase+" extremas, rendimiento excepcional";
                            } else {
                                clase = clase+" destacadas";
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
                    promedio = sumaGrupo / 10;
                    System.out.println("\nInforme parcial del grupo "+grupo);
                    System.out.printf("Total vendido: %.2f dólares%n", sumaGrupo);
                    System.out.printf("Promedio del grupo: %.2f dólares%n", promedio);
                    System.out.printf("Mayor valor: %.2f dólares%n", mayorGrupo);
                    System.out.printf("Menor valor: %.2f dólares%n", menorGrupo);
                    System.out.println("Registros de ventas sobresalientes: "+sobresalientesGrupo);
                    System.out.println("Registros extremos de 4800 dólares o más: "+extremosGrupo);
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
                        promedio = sumaGeneral / totalValido;
                    } else {
                        promedio = 0;
                    }

                    if (promedio <= 1000) {
                        if (mayorGeneral >= 4800) {
                            claseFinal = "RENDIMIENTO DESIGUAL CON DESTACADOS";
                        } else {
                            claseFinal = "RENDIMIENTO COMERCIAL BAJO";
                        }
                    } else {
                        if (promedio > 3000) {
                            claseFinal = "RENDIMIENTO COMERCIAL SOBRESALIENTE";
                        } else {
                            claseFinal = "RENDIMIENTO COMERCIAL ADECUADO";
                        }
                    }

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Grupos procesados: "+cantGrupos);
                    System.out.printf("Total procesado: %.2f dólares%n", sumaGeneral);
                    System.out.println("Cantidad de registros válidos: "+totalValido);
                    System.out.println("Cantidad de registros rechazados: "+totalRechazado);
                    System.out.printf("Promedio general: %.2f dólares%n", promedio);
                    System.out.printf("Mayor valor: %.2f dólares en el grupo %d, registro %d%n", mayorGeneral, grupoMayor, registroMayor);
                    System.out.printf("Menor valor: %.2f dólares en el grupo %d, registro %d%n", menorGeneral, grupoMenor, registroMenor);
                    System.out.println("Registros justo en los límites permitidos: "+enLimiteGeneral);

                    if (totalValido > 0) {
                        System.out.printf("Porcentaje de registros rechazados: %.2f%%%n", totalRechazado * 100.0f / (totalValido + totalRechazado));
                        System.out.printf("Porcentaje de ventas sobresalientes: %.2f%%%n", sobresalientesGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de registros extremos: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo el mayor rendimiento con %.2f dólares, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo el menor rendimiento con %.2f dólares, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
                    }
                    System.out.printf("La diferencia entre ambos grupos es de %.2f dólares.%n", sumaMas - sumaMenos);
                }
                break;
            case 3:
            }
        } while (opcion != 3);

        System.out.println("Programa finalizado");
        sc.close();
    }
}