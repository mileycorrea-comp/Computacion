package Ejercicios20;
import java.util.Scanner;

//Sistema avanzado del sistema de facturación

public class Ejer_dif_508 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clase = "";
        String nivel = "";
        String ciclo = "";
        String claseFinal = "";
        int opcion = 0;
        int cantGrupos = 0;
        int grupo = 0;
        int registro = 0;
        int rechazadosGrupo = 0;
        int granMontoGrupo = 0;
        int extremosGrupo = 0;
        int totalValido = 0;
        int totalRechazado = 0;
        int grupoMayor = 0;
        int registroMayor = 0;
        int grupoMenor = 0;
        int registroMenor = 0;
        int granMontoGeneral = 0;
        int extremosGeneral = 0;
        int grupoMas = 0;
        int grupoMenos = 0;
        float importe = 0.0f;
        float impuesto = 0.0f;
        float limite = 0.0f;
        float sumaGrupo = 0.0f;
        float impuestoGrupo = 0.0f;
        float mayorGrupo = 0.0f;
        float menorGrupo = 10001.0f;
        float sumaGeneral = 0.0f;
        float impuestoGeneral = 0.0f;
        float mayorGeneral = 0.0f;
        float menorGeneral = 10001.0f;
        float sumaMas = 0.0f;
        float sumaMenos = 80001.0f;
        float promedio = 0.0f;

        //menú hasta que el usuario salga
        do {
            System.out.println("\nSISTEMA AVANZADO DEL SISTEMA DE FACTURACIÓN");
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
                System.out.print("Ingrese la cantidad de grupos de facturas: ");
                cantGrupos = sc.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error, la cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                    cantGrupos = sc.nextInt();
                }

                //recorre los grupos
                for (grupo = 1; grupo <= cantGrupos; grupo++) {
                    System.out.println("\nProcesando el grupo "+grupo+" de "+cantGrupos);
                    sumaGrupo = 0;
                    impuestoGrupo = 0;
                    mayorGrupo = 0;
                    menorGrupo = 10001;
                    granMontoGrupo = 0;
                    extremosGrupo = 0;
                    rechazadosGrupo = 0;

                    //El grupo 1 es el de clientes corporativos y tiene un límite de factura alta 
                    if (grupo == 1) {
                        limite = 3000;
                    } else {
                        limite = 5000;
                    }

                    //8 registros por grupo
                    for (registro = 1; registro <= 8; registro++) {
                        System.out.print("Grupo "+grupo+", registro "+registro+", importe de 1 a 10000 dólares: ");
                        importe = sc.nextFloat();

                        //controla que el dato sea válido
                        while (importe < 1 || importe > 10000) {
                            totalRechazado++;
                            rechazadosGrupo++;
                            System.out.print("Registro inválido, el valor "+importe+" debe estar entre 1 y 10000. Ingrese nuevamente: ");
                            importe = sc.nextFloat();
                        }

                        //Cálculo del impuesto con IVA del 15%
                        impuesto = importe * 0.15f;

                        totalValido++;
                        sumaGrupo += importe;
                        sumaGeneral += importe;
                        impuestoGrupo += impuesto;
                        impuestoGeneral += impuesto;

                        //Valores extremos del grupo
                        if (importe > mayorGrupo) {
                            mayorGrupo = importe;
                        }
                        if (importe < menorGrupo) {
                            menorGrupo = importe;
                        }
                        //Valores extremos generales con su posición
                        if (importe > mayorGeneral) {
                            mayorGeneral = importe;
                            grupoMayor = grupo;
                            registroMayor = registro;
                        }
                        if (importe < menorGeneral) {
                            menorGeneral = importe;
                            grupoMenor = grupo;
                            registroMenor = registro;
                        }

                        //Condiciones para avisar del limite del importe
                        if (importe == 1) {
                            System.out.println("Aviso: el importe está en el límite mínimo permitido.");
                        }
                        if (importe == 10000) {
                            System.out.println("Advertencia: el importe está en el límite máximo permitido.");
                        }

                        //Condiciones para saber si necesita permiso y el inicio/fin del ciclo
                        if (importe >= 1000) {
                            nivel = "requiere autorización";
                        } else {
                            nivel = "sin autorización requerida";
                        }
                        if (registro <= 4) {
                            ciclo = "ciclo inicial de facturación";
                        } else {
                            ciclo = "ciclo final de facturación";
                        }

                        //Condición de las facturas
                        if (importe <= 100) {
                            clase = "FACTURA MENOR";
                            if (importe < 10) {
                                clase = clase+" de importe mínimo";
                            }
                        } else if (importe <= 1000) {
                            clase = "FACTURA ESTÁNDAR";
                            if (importe >= 800) {
                                clase = clase+" cercana a monto alto";
                            }
                        } else if (importe <= limite) {
                            clase = "FACTURA ALTA";
                        } else {
                            clase = "FACTURA DE GRAN MONTO";
                            granMontoGrupo++;
                            granMontoGeneral++;
                            if (importe >= 9000) {
                                extremosGrupo++;
                                extremosGeneral++;
                                clase = clase+" extrema, requiere auditoría";
                            } else {
                                clase = clase+" con revisión";
                            }
                        }
                        System.out.printf("Resultado: %s, %s, %s, IVA de %.2f dólares.%n", clase, nivel, ciclo, impuesto);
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
                    promedio = sumaGrupo / 8;
                    System.out.println("\nInforme parcial del grupo "+grupo);
                    System.out.printf("Subtotal: %.2f dólares%n", sumaGrupo);
                    System.out.printf("IVA del 15 por ciento: %.2f dólares%n", impuestoGrupo);
                    System.out.printf("Total con IVA: %.2f dólares%n", sumaGrupo + impuestoGrupo);
                    System.out.printf("Promedio del grupo: %.2f dólares%n", promedio);
                    System.out.printf("Mayor valor: %.2f dólares%n", mayorGrupo);
                    System.out.printf("Menor valor: %.2f dólares%n", menorGrupo);
                    System.out.println("Facturas de gran monto: "+granMontoGrupo);
                    System.out.println("Facturas extremas de 9000 dólares o más: "+extremosGrupo);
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
                        if (mayorGeneral >= 9000) {
                            claseFinal = "PICOS DE FACTURACIÓN";
                        } else {
                            claseFinal = "FACTURACIÓN BAJA ESTABLE";
                        }
                    } else {
                        if (promedio > 5000) {
                            claseFinal = "FACTURACIÓN DE GRAN VOLUMEN";
                        } else {
                            claseFinal = "FACTURACIÓN ALTA";
                        }
                    }

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Grupos procesados: "+cantGrupos);
                    System.out.printf("Total procesado: %.2f dólares%n", sumaGeneral);
                    System.out.printf("Total de IVA del 15 por ciento: %.2f dólares%n", impuestoGeneral);
                    System.out.printf("Total con impuestos: %.2f dólares%n", sumaGeneral + impuestoGeneral);
                    System.out.println("Cantidad de registros válidos: "+totalValido);
                    System.out.println("Cantidad de registros rechazados: "+totalRechazado);
                    System.out.printf("Promedio general: %.2f dólares%n", promedio);
                    System.out.printf("Mayor valor: %.2f dólares en el grupo %d, registro %d%n", mayorGeneral, grupoMayor, registroMayor);
                    System.out.printf("Menor valor: %.2f dólares en el grupo %d, registro %d%n", menorGeneral, grupoMenor, registroMenor);

                    if (totalValido > 0) {
                        System.out.printf("Porcentaje de registros rechazados: %.2f%%%n", totalRechazado * 100.0f / (totalValido + totalRechazado));
                        System.out.printf("Porcentaje de facturas de gran monto: %.2f%%%n", granMontoGeneral * 100.0f / totalValido);
                        System.out.printf("Porcentaje de facturas extremas: %.2f%%%n", extremosGeneral * 100.0f / totalValido);
                    }
                    System.out.println("Clasificación final: "+claseFinal);

                    System.out.println("\nComparación entre grupos");
                    if (sumaGeneral > 0) {
                        System.out.printf("El grupo %d tuvo el mayor monto con %.2f dólares, el %.2f%% del total.%n", grupoMas, sumaMas, sumaMas * 100.0f / sumaGeneral);
                        System.out.printf("El grupo %d tuvo el menor monto con %.2f dólares, el %.2f%% del total.%n", grupoMenos, sumaMenos, sumaMenos * 100.0f / sumaGeneral);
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