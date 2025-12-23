package ups.algoritmos.unidad1;

public class PracticaBusqueda {

    public static void main(String[] args) {

        int[] A = {3, 8, 12, 34, 84, 91, 110};

        // ================= BUSQUEDAS =================
        probarBusquedas(A, 45);
        System.out.println("\n=================================\n");
        probarBusquedas(A, 54);

        // ================= ORDENAMIENTOS =================
        System.out.println("\n=========== ORDENAMIENTOS ===========");

        int[] B1 = A.clone();
        System.out.println("Bubble Sort - Comparaciones: " + bubbleSort(B1));

        int[] B2 = A.clone();
        System.out.println("Selection Sort - Comparaciones: " + selectionSort(B2));

        int[] B3 = A.clone();
        System.out.println("Merge Sort - Comparaciones: " + mergeSort(B3));

        int[] B4 = A.clone();
        System.out.println("Shell Sort - Comparaciones: " + shellSort(B4));

        int[] B5 = A.clone();
        countingSort(B5);
        System.out.println("Counting Sort - Comparaciones: No aplica");

        int[] B6 = A.clone();
        radixSort(B6);
        System.out.println("Radix Sort - Comparaciones: No aplica");
    }

    // ================= PRUEBA DE BUSQUEDAS =================
    private static void probarBusquedas(int[] A, int x) {
        System.out.println("ARRAY: [3, 8, 12, 34, 84, 91, 110]");
        System.out.println("Buscar: " + x + "\n");

        System.out.println("=== SECUENCIAL ===");
        busquedaSecuencial(A, x);

        System.out.println("\n=== BINARIA ===");
        busquedaBinaria(A, x);

        System.out.println("\n=== INTERPOLACION ===");
        busquedaInterpolacion(A, x);
    }

    // ================= BUSQUEDA SECUENCIAL =================
    public static int busquedaSecuencial(int[] a, int x) {
        int comparaciones = 0;

        for (int i = 0; i < a.length; i++) {
            comparaciones++;
            if (a[i] == x) {
                System.out.println("Encontrado en posición " + i);
                System.out.println("Comparaciones: " + comparaciones);
                return i;
            }
        }

        System.out.println("No encontrado");
        System.out.println("Comparaciones: " + comparaciones);
        return -1;
    }

    // ================= BUSQUEDA BINARIA =================
    public static int busquedaBinaria(int[] a, int x) {
        int inicio = 0, fin = a.length - 1;
        int comparaciones = 0;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            comparaciones++;
            if (a[medio] == x) {
                System.out.println("Encontrado en posición " + medio);
                System.out.println("Comparaciones: " + comparaciones);
                return medio;
            }

            comparaciones++;
            if (a[medio] < x) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        System.out.println("No encontrado");
        System.out.println("Comparaciones: " + comparaciones);
        return -1;
    }

    // ================= BUSQUEDA INTERPOLACION =================
    public static int busquedaInterpolacion(int[] a, int x) {
        int inicio = 0, fin = a.length - 1;
        int comparaciones = 0;

        while (inicio <= fin && x >= a[inicio] && x <= a[fin]) {
            int pos = inicio + (int) (((long) (x - a[inicio]) * (fin - inicio)) / (a[fin] - a[inicio]));

            comparaciones++;
            if (a[pos] == x) {
                System.out.println("Encontrado en posición " + pos);
                System.out.println("Comparaciones: " + comparaciones);
                return pos;
            }

            comparaciones++;
            if (a[pos] < x) {
                inicio = pos + 1;
            } else {
                fin = pos - 1;
            }
        }

        System.out.println("No encontrado");
        System.out.println("Comparaciones: " + comparaciones);
        return -1;
    }

    // ================= BUBBLE SORT =================
    public static int bubbleSort(int[] a) {
        int comparaciones = 0;
        boolean cambio;

        for (int i = 0; i < a.length - 1; i++) {
            cambio = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                comparaciones++;
                if (a[j] > a[j + 1]) {
                    int tmp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = tmp;
                    cambio = true;
                }
            }
            if (!cambio) break;
        }
        return comparaciones;
    }

    // ================= SELECTION SORT =================
    public static int selectionSort(int[] a) {
        int comparaciones = 0;

        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                comparaciones++;
                if (a[j] < a[min]) min = j;
            }
            int tmp = a[min];
            a[min] = a[i];
            a[i] = tmp;
        }
        return comparaciones;
    }

    // ================= MERGE SORT =================
    public static int mergeSort(int[] a) {
        int[] temp = new int[a.length];
        return mergeRec(a, temp, 0, a.length - 1);
    }

    private static int mergeRec(int[] a, int[] temp, int left, int right) {
        int comp = 0;
        if (left < right) {
            int mid = (left + right) / 2;
            comp += mergeRec(a, temp, left, mid);
            comp += mergeRec(a, temp, mid + 1, right);
            comp += merge(a, temp, left, mid, right);
        }
        return comp;
    }

    private static int merge(int[] a, int[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left, comp = 0;

        while (i <= mid && j <= right) {
            comp++;
            if (a[i] <= a[j]) temp[k++] = a[i++];
            else temp[k++] = a[j++];
        }
        while (i <= mid) temp[k++] = a[i++];
        while (j <= right) temp[k++] = a[j++];

        for (int p = left; p <= right; p++) a[p] = temp[p];
        return comp;
    }

    // ================= SHELL SORT =================
    public static int shellSort(int[] a) {
        int comparaciones = 0;

        for (int gap = a.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < a.length; i++) {
                int temp = a[i];
                int j = i;

                while (j >= gap && a[j - gap] > temp) {
                    comparaciones++;
                    a[j] = a[j - gap];
                    j -= gap;
                }
                a[j] = temp;
            }
        }

        return comparaciones;
    }

    // ================= COUNTING SORT =================
    public static void countingSort(int[] a) {
        int max = a[0];
        for (int v : a) if (v > max) max = v;

        int[] count = new int[max + 1];

        for (int v : a) count[v]++;

        int idx = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                a[idx++] = i;
                count[i]--;
            }
        }
    }

    // ================= RADIX SORT =================
    public static void radixSort(int[] a) {
        int max = a[0];
        for (int v : a) if (v > max) max = v;

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingByDigit(a, exp);
        }
    }

    private static void countingByDigit(int[] a, int exp) {
        int[] output = new int[a.length];
        int[] count = new int[10];

        for (int v : a) {
            int d = (v / exp) % 10;
            count[d]++;
        }

        for (int i = 1; i < 10; i++) count[i] += count[i - 1];

        for (int i = a.length - 1; i >= 0; i--) {
            int d = (a[i] / exp) % 10;
            output[--count[d]] = a[i];
        }

        System.arraycopy(output, 0, a, 0, a.length);
    }
}
