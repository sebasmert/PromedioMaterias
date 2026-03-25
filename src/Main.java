import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese número de estudiantes: ");
        int estu = sc.nextInt();
        System.out.print("Ingrese número de materias: ");
        int materias = sc.nextInt();
        double[][] notas = new double[estu][materias];
        for (int i = 0; i < estu; i++) {
            for (int j = 0; j < materias; j++) {
                do {
                    System.out.print("Nota estudiante " + (i + 1) +
                            ", materia " + (j + 1) + " (0 a 5): ");
                    notas[i][j] = sc.nextDouble();
                    if (notas[i][j] < 0 || notas[i][j] > 5) {
                        System.out.println("La Nota es inválida. Intente Otra Vez.");
                    }

                } while (notas[i][j] < 0 || notas[i][j] > 5);
            }
        }
        System.out.println("Tabla de notas:");
        for (int i = 0; i < estu; i++) {
            for (int j = 0; j < materias; j++) {
                System.out.print(notas[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Promedio por estudiante:");
        for (int i = 0; i < estu; i++) {
            double suma = 0;
            for (int j = 0; j < materias; j++) {
                suma += notas[i][j];
            }
            double prom = suma / materias;
            System.out.println("Estudiante " + (i + 1) + ": " + prom);
        }
        System.out.println("Promedio por materia:");
        for (int j = 0; j < materias; j++) {
            double suma = 0;
            for (int i = 0; i < estu; i++) {
                suma += notas[i][j];
            }
            double prom = suma / estu;
            System.out.println("Materia " + (j + 1) + ": " + prom);
        }
        double sumtolt = 0;
        int totnot = estu * materias;
        for (int i = 0; i < estu; i++) {
            for (int j = 0; j < materias; j++) {
                sumtolt += notas[i][j];
            }
        }
        double promgen = sumtolt / totnot;
        System.out.println("Promedio general: "+promgen);
    }
}