package APES;
import java.util.Scanner;

public class APE9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float x = 0.0f;
        float y = 0.0f;
        double r = 0.0;
        double angulo = 0.0;
        String coords_rectangulares = "";
        String aux = "";
        String norteSur = "";
        String esteOeste = "";
        String salir = "";

        do {
            System.out.println("\nIngrese las coordenadas rectangulares (x;y):");
            coords_rectangulares = sc.nextLine();

            //Opcion parar programa 
            if (coords_rectangulares.trim().equalsIgnoreCase("salir")) {
                System.out.println("Fin");
                break;
            }
            aux = "";

            //Separar con ; a X de Y 
            for (int i = 0; i < coords_rectangulares.length(); i++) {
                if (coords_rectangulares.charAt(i) == ';') {
                    x = Float.parseFloat(aux.trim());
                    aux = ""; 
                } else {
                    aux = aux + coords_rectangulares.charAt(i);
                }
            }

            //lo que queda es el valor de Y
            y = Float.parseFloat(aux.trim());

            r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));

            //Comprobar si está en el origen (0, 0)
            if (x == 0 && y == 0) {
                System.out.println("Su coordenada se encuentra en el origen: (0; 0°)");
            } else {
                
                //Calculo del ángulo 
                if (y == 0) {
                angulo = 90.0;
                } else {
                    double radianes = Math.atan(Math.abs(x) / Math.abs(y));
                    angulo = Math.toDegrees(radianes);
                }

                //Condicion para Norte o Sur
                if (y >= 0) {
                    norteSur = "N";
                } else {
                    norteSur = "S";
                }

                //Condicion para Este u Oeste
                if (x >= 0) {
                    esteOeste = "E";
                } else {
                    esteOeste = "O";
                }
            }
            System.out.printf("Su coordenada geográfica es: %.2f; %s %.2f° %s\n", r, norteSur, angulo, esteOeste);
            System.out.println("\nEscriba 'salir' para finalizar el programa");
        }   while (coords_rectangulares != salir); 

        sc.close();
    }
}
