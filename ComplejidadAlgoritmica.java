import java.util.*;

/**
 * Tarea #1: Teoria de la Complejidad y Eficiencia Algoritmica
 * Universidad Politecnica Salesiana
 * * Estudiante: Paul Mateo Ramos Toapanta
 * Asignatura: Algoritmos y Estructura de Datos
 * Fecha: 08/02/2026
 * * DESCRIPCION:
 * Sistema de analisis de algoritmos que incluye:
 * 1. Generacion de matrices aleatorias.
 * 2. Comparacion de algoritmos de busqueda (Secuencial, Binaria, Interpolacion).
 * 3. Comparacion de algoritmos de ordenamiento (Bubble, Merge, Shell, etc.).
 * 4. Problema de optimizacion (Kadane vs Fuerza Bruta).
 */
public class ComplejidadAlgoritmica {

    // --- VARIABLES GLOBALES ---
    static int[][] matriz;
    static int[] vectorAplanado; // Version 1D de la matriz para facilitar ordenamientos
    static final int FILAS = 1000;
    static final int COLS = 1000;
    static Scanner scanner = new Scanner(System.in);

    // --- METODO PRINCIPAL ---
    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            // Interfaz "Clean ASCII" para evitar errores de codificacion en Windows
            System.out.println("\n=======================================================");
            System.out.println("   SISTEMA DE ANALISIS ALGORITMICO - PAUL RAMOS");
            System.out.println("=======================================================");
            System.out.println("1. Generar Matriz (1000x1000) [Requisito 1]");
            System.out.println("2. Pruebas de Busqueda (Binaria, Secuencial, Interpolacion)");
            System.out.println("3. Pruebas de Ordenamiento (Bubble, Merge, Radix, etc.)");
            System.out.println("4. Problema de Optimizacion (Subarray Maximo)");
            System.out.println("5. Salir");
            System.out.println("=======================================================");
            System.out.print("Seleccione una opcion: ");

            int opcion = leerEntero();

            switch (opcion) {
                case 1:
                    generarMatriz();
                    break;
                case 2:
                    menuBusqueda();
                    break;
                case 3:
                    menuOrdenamiento();
                    break;
                case 4:
                    ejecutarProblemaOptimizado();
                    break;
                case 5:
                    salir = true;
                    break;
                default:
                    System.out.println("(!) Opcion no valida. Intente de nuevo.");
            }
        }
        System.out.println("Fin de la ejecucion.");
    }

    // --- 1. GESTION DE MATRIZ ---
    public static void generarMatriz() {
        System.out.println("\n[Procesando] Generando matriz de 1000x1000 con valores aleatorios (+/-)...");
        matriz = new int[FILAS][COLS];
        vectorAplanado = new int[FILAS * COLS];
        Random rand = new Random();
        int k = 0;
        
        // Llenado con valores entre -10,000 y 10,000
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLS; j++) {
                int val = rand.nextInt(20000) - 10000; 
                matriz[i][j] = val;
                vectorAplanado[k++] = val;
            }
        }
        System.out.println("(OK) Matriz generada exitosamente. Total elementos: " + (FILAS * COLS));
        System.out.println("Muestra de los primeros 10 elementos: " + Arrays.toString(Arrays.copyOf(vectorAplanado, 10)));
    }

    // --- 2. BUSQUEDA ---
    public static void menuBusqueda() {
        if (vectorAplanado == null) {
            System.out.println("(!) Error: Primero genere la matriz (Opcion 1).");
            return;
        }

        System.out.print("\nIngrese el numero X a buscar: ");
        int x = leerEntero();
        
        // Copia para no alterar el original, ya que Busqueda Binaria e Interpolacion requieren orden
        int[] dataOrdenada = Arrays.copyOf(vectorAplanado, vectorAplanado.length);
        Arrays.sort(dataOrdenada); 
        
        System.out.println("\n--- Resultados de Busqueda para X=" + x + " ---");
        
        // A. Busqueda Secuencial (O(n))
        long inicio = System.nanoTime();
        int resSec = busquedaSecuencial(vectorAplanado, x);
        long fin = System.nanoTime();
        System.out.printf("Secuencial (O(n)): \tIndice encontrado: %d \tTiempo: %,d ns\n", resSec, (fin - inicio));

        // B. Busqueda Binaria (O(log n))
        inicio = System.nanoTime();
        int resBin = Arrays.binarySearch(dataOrdenada, x);
        fin = System.nanoTime();
        System.out.printf("Binaria (O(log n)): \tEncontrado (en ordenado) \tTiempo: %,d ns\n", (fin - inicio));

        // C. Busqueda Interpolacion (O(log log n))
        inicio = System.nanoTime();
        int resInter = busquedaInterpolacion(dataOrdenada, x);
        fin = System.nanoTime();
        System.out.printf("Interpolacion:   \tIndice encontrado: %d \tTiempo: %,d ns\n", resInter, (fin - inicio));
    }

    public static int busquedaSecuencial(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) return i;
        }
        return -1;
    }

    public static int busquedaInterpolacion(int[] arr, int x) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi && x >= arr[lo] && x <= arr[hi]) {
            if (lo == hi) {
                if (arr[lo] == x) return lo;
                return -1;
            }
            // Formula de interpolacion para estimar la posicion
            int pos = lo + (((hi - lo) / (arr[hi] - arr[lo])) * (x - arr[lo]));
            
            if (arr[pos] == x) return pos;
            if (arr[pos] < x) lo = pos + 1;
            else hi = pos - 1;
        }
        return -1;
    }

    // --- 3. ORDENAMIENTO ---
    public static void menuOrdenamiento() {
        if (vectorAplanado == null) {
            System.out.println("(!) Error: Primero genere la matriz.");
            return;
        }
        
        System.out.println("\n--- Test de Algoritmos de Ordenamiento ---");
        System.out.println("NOTA: Bubble e Insertion Sort son muy lentos (O(n^2)).");
        System.out.println("Se ejecutaran con solo 10,000 datos para evitar congelar el sistema.");
        System.out.println("Los algoritmos rapidos (Merge, Radix) procesaran el 1,000,000 completo.");
        
        int[] subset = Arrays.copyOf(vectorAplanado, 10000);
        int[] fullset = Arrays.copyOf(vectorAplanado, vectorAplanado.length);

        // Bubble Sort
        System.out.print("\n[1/6] Ejecutando Bubble Sort (10k datos)... ");
        int[] copiaBubble = Arrays.copyOf(subset, subset.length);
        long t1 = System.currentTimeMillis();
        bubbleSort(copiaBubble);
        long t2 = System.currentTimeMillis();
        System.out.println("Tiempo: " + (t2 - t1) + " ms");

        // Insertion Sort
        System.out.print("[2/6] Ejecutando Insertion Sort (10k datos)... ");
        int[] copiaIns = Arrays.copyOf(subset, subset.length);
        t1 = System.currentTimeMillis();
        insertionSort(copiaIns);
        t2 = System.currentTimeMillis();
        System.out.println("Tiempo: " + (t2 - t1) + " ms");

        // Merge Sort
        System.out.print("[3/6] Ejecutando Merge Sort (1M datos)... ");
        int[] copiaMerge = Arrays.copyOf(fullset, fullset.length);
        t1 = System.currentTimeMillis();
        mergeSort(copiaMerge, copiaMerge.length);
        t2 = System.currentTimeMillis();
        System.out.println("Tiempo: " + (t2 - t1) + " ms");

        // Shell Sort
        System.out.print("[4/6] Ejecutando Shell Sort (1M datos)... ");
        int[] copiaShell = Arrays.copyOf(fullset, fullset.length);
        t1 = System.currentTimeMillis();
        shellSort(copiaShell);
        t2 = System.currentTimeMillis();
        System.out.println("Tiempo: " + (t2 - t1) + " ms");
        
        // Counting Sort
        System.out.print("[5/6] Ejecutando Counting Sort (1M datos)... ");
        int[] copiaCount = Arrays.copyOf(fullset, fullset.length);
        t1 = System.currentTimeMillis();
        countingSort(copiaCount);
        t2 = System.currentTimeMillis();
        System.out.println("Tiempo: " + (t2 - t1) + " ms");

        // Radix Sort
        System.out.print("[6/6] Ejecutando Radix Sort (1M datos)... ");
        int[] copiaRadix = Arrays.copyOf(fullset, fullset.length);
        t1 = System.currentTimeMillis();
        radixSort(copiaRadix);
        t2 = System.currentTimeMillis();
        System.out.println("Tiempo: " + (t2 - t1) + " ms");
    }

    // --- IMPLEMENTACIONES DE ORDENAMIENTO ---
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void mergeSort(int[] a, int n) {
        if (n < 2) return;
        int mid = n / 2;
        int[] l = new int[mid];
        int[] r = new int[n - mid];
        System.arraycopy(a, 0, l, 0, mid);
        System.arraycopy(a, mid, r, 0, n - mid);
        mergeSort(l, mid);
        mergeSort(r, n - mid);
        merge(a, l, r, mid, n - mid);
    }
    
    public static void merge(int[] a, int[] l, int[] r, int left, int right) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (l[i] <= r[j]) a[k++] = l[i++];
            else a[k++] = r[j++];
        }
        while (i < left) a[k++] = l[i++];
        while (j < right) a[k++] = r[j++];
    }

    public static void shellSort(int arr[]) {
        int n = arr.length;
        for (int gap = n/2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i += 1) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap)
                    arr[j] = arr[j - gap];
                arr[j] = temp;
            }
        }
    }
    
    // Counting sort: Adaptado para manejar negativos (Desplazamiento de indices)
    public static void countingSort(int[] arr) {
        if (arr.length == 0) return;
        int max = Arrays.stream(arr).max().getAsInt();
        int min = Arrays.stream(arr).min().getAsInt();
        int range = max - min + 1;
        int count[] = new int[range];
        int output[] = new int[arr.length];
        
        for (int i = 0; i < arr.length; i++) count[arr[i] - min]++;
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];
        
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }
    
    // Radix sort: Usa offset para manejar negativos correctamente
    public static void radixSort(int[] arr) {
        if (arr.length == 0) return;
        int min = Arrays.stream(arr).min().getAsInt();
        
        // Paso 1: Hacer todos positivos temporalmente
        for(int i=0; i<arr.length; i++) arr[i] -= min; 
        
        int max = Arrays.stream(arr).max().getAsInt();
        // Paso 2: Ordenar por digitos
        for (int exp = 1; max / exp > 0; exp *= 10) countSortForRadix(arr, arr.length, exp);
        
        // Paso 3: Regresar a valores originales (negativos)
        for(int i=0; i<arr.length; i++) arr[i] += min; 
    }
    
    public static void countSortForRadix(int arr[], int n, int exp) {
        int output[] = new int[n];
        int i;
        int count[] = new int[10];
        Arrays.fill(count, 0);
        for (i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (i = 1; i < 10; i++) count[i] += count[i - 1];
        for (i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        for (i = 0; i < n; i++) arr[i] = output[i];
    }

    // --- 4. PROBLEMA DE OPTIMIZACION (Actividad 2) ---
    public static void ejecutarProblemaOptimizado() {
        System.out.println("\n--- Problema: Suma Maxima de Sub-Array (Kadane's Algorithm) ---");
        System.out.println("Contexto: Encontrar la secuencia contigua dentro del arreglo que tenga la suma mayor.");
        System.out.println("Datos: 10,000 elementos aleatorios (+/-).");
        
        // Generar datos de prueba
        int[] datos = new int[10000];
        Random r = new Random();
        for(int i=0; i<datos.length; i++) datos[i] = r.nextInt(200) - 100;
        
        // Solucion 1: Fuerza Bruta (O(n^2))
        long t1 = System.nanoTime();
        int maxBruta = solucionFuerzaBruta(datos);
        long t2 = System.nanoTime();
        System.out.printf("Solucion Generica (O(n^2)):   Suma=%d \tTiempo: %,d ns\n", maxBruta, (t2-t1));
        
        // Solucion 2: Optimizada (Kadane O(n))
        t1 = System.nanoTime();
        int maxOpt = solucionOptimizada(datos);
        t2 = System.nanoTime();
        System.out.printf("Solucion Optimizada (O(n)): Suma=%d \tTiempo: %,d ns\n", maxOpt, (t2-t1));
        
        System.out.println("Conclusion: Kadane es lineal O(n) y mucho mas eficiente que la fuerza bruta O(n^2).");
    }

    public static int solucionFuerzaBruta(int[] arr) {
        int maxSoFar = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int currentSum = 0;
            for (int j = i; j < arr.length; j++) {
                currentSum += arr[j];
                if (currentSum > maxSoFar) maxSoFar = currentSum;
            }
        }
        return maxSoFar;
    }

    public static int solucionOptimizada(int[] arr) { 
        // Algoritmo de Kadane: Recorre una sola vez el arreglo
        int maxSoFar = Integer.MIN_VALUE;
        int maxEndingHere = 0;
        for (int i = 0; i < arr.length; i++) {
            maxEndingHere = maxEndingHere + arr[i];
            if (maxSoFar < maxEndingHere) maxSoFar = maxEndingHere;
            if (maxEndingHere < 0) maxEndingHere = 0;
        }
        return maxSoFar;
    }

    // Utilitario para leer enteros sin romper el programa si el usuario escribe letras
    public static int leerEntero() {
        try { return Integer.parseInt(scanner.nextLine()); } 
        catch (Exception e) { return -1; }
    }
}