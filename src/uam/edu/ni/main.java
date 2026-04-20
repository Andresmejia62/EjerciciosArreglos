package uam.edu.ni;
import javax.swing.JOptionPane;
import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        int opcion;

        do {
            String menu = "--- Ejercicios de arreglos ---\n" +
                    "1. Suma de elementos\n" +
                    "2. Número mayor\n" +
                    "3. Contar elementos pares\n" +
                    "4. Invertir un arreglo\n" +
                    "5. Eliminar duplicados\n" +
                    "6. Salir\n\n" +
                    "Seleccione una opción:";

            String input = JOptionPane.showInputDialog(menu);

            // Validar si el usuario presionó "Cancelar" o cerró la ventana
            if (input == null) {
                opcion = 6;
            } else {
                opcion = Integer.parseInt(input);
            }

            switch (opcion) {
                case 1:
                    int[] a1 = {5, 10, 15, 20};
                    int suma = 0;
                    for (int n : a1) suma += n;
                    JOptionPane.showMessageDialog(null, "Arreglo: " + Arrays.toString(a1) + "\nSuma total: " + suma);
                    break;

                case 2:
                    int[] a2 = {3, 8, 2, 15, 7};
                    int mayor = a2[0];
                    for (int n : a2) if (n > mayor) mayor = n;
                    JOptionPane.showMessageDialog(null, "Arreglo: " + Arrays.toString(a2) + "\nNúmero mayor: " + mayor);
                    break;

                case 3:
                    int[] a3 = {1, 2, 3, 4, 5, 6};
                    int pares = 0;
                    for (int n : a3) if (n % 2 == 0) pares++;
                    JOptionPane.showMessageDialog(null, "Arreglo: " + Arrays.toString(a3) + "\nTotal pares: " + pares);
                    break;

                case 4:
                    int[] a4 = {1, 2, 3, 4};
                    int n4 = a4.length;
                    for (int i = 0; i < n4 / 2; i++) {
                        int temp = a4[i];
                        a4[i] = a4[n4 - 1 - i];
                        a4[n4 - 1 - i] = temp;
                    }
                    JOptionPane.showMessageDialog(null, "Resultado invertido: " + Arrays.toString(a4));
                    break;

                case 5:
                    int[] a5 = {1, 2, 2, 3, 4, 4, 5};
                    int[] tempArr = new int[a5.length];
                    int count = 0;
                    for (int i = 0; i < a5.length; i++) {
                        boolean repetido = false;
                        for (int k = 0; k < count; k++) {
                            if (a5[i] == tempArr[k]) {
                                repetido = true;
                                break;
                            }
                        }
                        if (!repetido) tempArr[count++] = a5[i];
                    }
                    int[] unico = Arrays.copyOf(tempArr, count);
                    JOptionPane.showMessageDialog(null, "Original: " + Arrays.toString(a5) + "\nSin duplicados: " + Arrays.toString(unico));
                    break;

                case 6:
                    JOptionPane.showMessageDialog(null, "Saliendo...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } while (opcion != 6);
    }
}