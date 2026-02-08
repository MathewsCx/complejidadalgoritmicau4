# Sistema de Análisis de Complejidad Algorítmica 🚀

Este proyecto implementa un entorno de laboratorio en **Java** para el análisis empírico de la complejidad computacional (Big-O). Se evalúa el rendimiento de diversos algoritmos de búsqueda, ordenamiento y optimización sobre grandes volúmenes de datos ($N = 10^6$).

**Asignatura:** Algoritmos y Estructura de Datos  
**Unidad:** 4 - Teoría de la Complejidad  
**Desarrollador:** Paul Mateo Ramos Toapanta  
**Institución:** Universidad Politécnica Salesiana  

---

## 📋 Características del Sistema

El software cuenta con una interfaz de consola (CLI) modular que permite realizar las siguientes pruebas de estrés:

### 1. Generación de Carga de Trabajo
- Generación de matrices de $1000 \times 1000$ (1 millón de elementos).
- Datos pseudoaleatorios en el rango $[-10,000, 10,000]$.
- "Aplanamiento" de matriz 2D a vector 1D para optimización de caché.

### 2. Algoritmos de Búsqueda (Search)
Comparativa de eficiencia en recuperación de datos:
- **Búsqueda Secuencial:** $O(n)$
- **Búsqueda Binaria:** $O(\log n)$ (Requiere pre-ordenamiento)
- **Búsqueda por Interpolación:** $O(\log(\log n))$

### 3. Algoritmos de Ordenamiento (Sort)
Benchmark de algoritmos comparativos vs. no comparativos:
- **Cuadráticos ($O(n^2)$):** Bubble Sort, Insertion Sort.
- **Logarítmicos ($O(n \log n)$):** Merge Sort, Shell Sort.
- **Lineales ($O(n+k)$):** Counting Sort, Radix Sort.

### 4. Problema de Optimización
Solución al problema *Maximum Subarray Sum*:
- **Fuerza Bruta:** Implementación ingenua $O(n^2)$.
- **Algoritmo de Kadane:** Implementación optimizada con programación dinámica $O(n)$.

---

## 🛠️ Tecnologías

* **Lenguaje:** Java (JDK 17+)
* **Herramientas:** VS Code / Eclipse / NetBeans
* **Validación Teórica:** [OptiKit Big-O Calculator](https://optikit.app/tools/desarrollo-web-diseno/interactive-big-o-calculator)

---

## 🚀 Instalación y Ejecución

1.  **Clonar el repositorio:**
    ```bash
    git clone [https://github.com/TU_USUARIO/complejidadalgoritmicau4.git](https://github.com/TU_USUARIO/complejidadalgoritmicau4.git)
    ```
2.  **Compilar el código:**
    ```bash
    javac ComplejidadAlgoritmica.java
    ```
3.  **Ejecutar el sistema:**
    ```bash
    java ComplejidadAlgoritmica
    ```
    *(Nota: Asegúrese de que su consola soporte codificación UTF-8 para visualizar correctamente el menú).*

---

## 📊 Resultados Destacados

El análisis empírico arrojó los siguientes resultados críticos:

| Algoritmo | Complejidad | Tiempo (1M datos) | Observación |
| :--- | :--- | :--- | :--- |
| **Counting Sort** | $O(n+k)$ | **22 ms** | El algoritmo más rápido registrado. |
| **Merge Sort** | $O(n \log n)$ | 131 ms | Alta estabilidad. |
| **Bubble Sort** | $O(n^2)$ | > 1 Hora (est.) | Inviable para $N=10^6$. |
| **Kadane (Optimizado)** | $O(n)$ | **0.2 ms** | 70x más rápido que la fuerza bruta. |

---

## 📄 Licencia
Este proyecto es de uso académico y educativo.