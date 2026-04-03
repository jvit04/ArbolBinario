import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        // 1. Creamos un comparador para Strings
        Comparator<String> cmpString = new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return a.compareTo(b);
            }
        };

        NodoArbolBinario<String> a, b, c, d, e;
        a = new NodoArbolBinario<>("A");
        b = new NodoArbolBinario<>("B");
        c = new NodoArbolBinario<>("C");
        d = new NodoArbolBinario<>("D");
        e = new NodoArbolBinario<>("E");

        a.setArbolIzq(b);
        a.setArbolDer(c);
        b.setArbolIzq(d);
        d.setArbolDer(e);

        // ¡IMPORTANTE! Pasamos el comparador al constructor
        ArbolBinario<String> arbol = new ArbolBinario<>(a, cmpString);

        // ÁRBOL ESPEJO
        NodoArbolBinario<String> a2, b2, c2, d2, e2;
        a2 = new NodoArbolBinario<>("A");
        b2 = new NodoArbolBinario<>("B");
        c2 = new NodoArbolBinario<>("C");
        d2 = new NodoArbolBinario<>("D");
        e2 = new NodoArbolBinario<>("E");

        a2.setArbolIzq(c2);
        a2.setArbolDer(b2);
        b2.setArbolDer(d2);
        d2.setArbolIzq(e2);

        ArbolBinario<String> arbolEspejo = new ArbolBinario<>(a2, cmpString);
        ArbolBinario<String> arbolEspejo1 = arbol.crearEspejo();

        System.out.println("--- FUNCIONES BÁSICAS ---");
        System.out.println("Número de nodos: " + arbol.cuantosNodos());
        System.out.println("Nivel máximo del árbol: " + arbol.nivelMax());

        System.out.println("\nPreorden: ");
        arbol.preOrden();
        System.out.println("\nEnorden:");
        arbol.enOrden();
        arbolEspejo1.enOrden();
        System.out.println("\nPostorden:");
        arbol.postOrden();

        System.out.println("\n--- FUNCIONES TAREA ---");
        System.out.println("Nodos en el nivel 1: " + arbol.nodosEnNivel(1));
        System.out.println("Nodos en el nivel 2: " + arbol.nodosEnNivel(2));
        System.out.println("Número de hojas: " + arbol.contarHojas());
        System.out.println("Mayor valor del árbol: " + arbol.mayorValor());

        System.out.println("¿El árbol original es espejo de arbolEspejo?: " + arbol.esEspejo(arbolEspejo1));

        System.out.println("¿El árbol original es espejo de sí mismo?: " + arbol.esEspejo(arbol));
        System.out.println("¿Está lleno el árbol?: " + arbol.estaLLeno());
        System.out.println("¿Está equilibrado el árbol?: " + arbol.estaEquilibrado());

        // =========================================================
        //               NUEVAS PRUEBAS PARA ES_HEAP
        // =========================================================
        System.out.println("\n--- \uD83C\uDFD7️ PRUEBAS DE HEAP ---");

        // El árbol original de Strings fallará porque el nodo D solo tiene hijo derecho (hay un hueco)
        System.out.println("1. Árbol original de Strings ¿es Min-Heap?: " + arbol.esHeap(true) + " (Debe ser false por tener huecos)");

        // 2. Creamos un comparador para Integers
        Comparator<Integer> cmpInt = new Comparator<Integer>() {
            @Override
            public int compare(Integer num1, Integer num2) {
                return num1.compareTo(num2);
            }
        };

        /* CREAMOS UN MIN-HEAP PERFECTO:
                  1
                /   \
               2     3
              / \
             4   5
        */
        NodoArbolBinario<Integer> n1 = new NodoArbolBinario<>(1);
        NodoArbolBinario<Integer> n2 = new NodoArbolBinario<>(2);
        NodoArbolBinario<Integer> n3 = new NodoArbolBinario<>(3);
        NodoArbolBinario<Integer> n4 = new NodoArbolBinario<>(4);
        NodoArbolBinario<Integer> n5 = new NodoArbolBinario<>(5);

        n1.setArbolIzq(n2);
        n1.setArbolDer(n3);
        n2.setArbolIzq(n4);
        n2.setArbolDer(n5);

        ArbolBinario<Integer> minHeap = new ArbolBinario<>(n1, cmpInt);
        System.out.println("2. Árbol Completo [1,2,3,4,5] ¿es Min-Heap?: " + minHeap.esHeap(true) + " (Debe ser TRUE ✅)");
        System.out.println("3. Árbol Completo [1,2,3,4,5] ¿es Max-Heap?: " + minHeap.esHeap(false) + " (Debe ser false ❌)");

        /* CREAMOS UN ÁRBOL CON UN HUECO (Rompemos la regla de forma)
                  1
                /   \
               2     3
                \  <-- FALTA EL HIJO IZQUIERDO DE 2 (Hueco)
                 5
        */
        NodoArbolBinario<Integer> h1 = new NodoArbolBinario<>(1);
        NodoArbolBinario<Integer> h2 = new NodoArbolBinario<>(2);
        NodoArbolBinario<Integer> h3 = new NodoArbolBinario<>(3);
        NodoArbolBinario<Integer> h5 = new NodoArbolBinario<>(5);

        h1.setArbolIzq(h2);
        h1.setArbolDer(h3);
        h2.setArbolDer(h5); // Le ponemos hijo derecho pero no izquierdo

        ArbolBinario<Integer> heapConHueco = new ArbolBinario<>(h1, cmpInt);
        System.out.println("4. Árbol con hueco a la izquierda ¿es Min-Heap?: " + heapConHueco.esHeap(true) + " (Debe ser false ❌ por la forma)");

        System.out.println("Recorrido por anchura");
        System.out.println(arbol.recorridoAnchura());

        // =========================================================
        //     NUEVAS PRUEBAS PARA RECORRIDO EN ANCHURA (NIVELES)
        // =========================================================
        System.out.println("\n--- \uD83D\uDCCD PRUEBAS DE RECORRIDO ENTRE NIVELES ---");

        // Estructura actual de 'arbol':
        // Nivel 1: A
        // Nivel 2: B, C
        // Nivel 3: D
        // Nivel 4: E

        System.out.println("Niveles 1 al 2: " + arbol.recorridoAnchuraEntreNiveles(1, 2));
        // Esperado: [A, B, C]

        System.out.println("Niveles 2 al 3: " + arbol.recorridoAnchuraEntreNiveles(2, 3));
        // Esperado: [B, C, D]

        System.out.println("Niveles 2 al 4: " + arbol.recorridoAnchuraEntreNiveles(2, 4));
        // Esperado: [B, C, D, E]

        System.out.println("Niveles 3 al 4: " + arbol.recorridoAnchuraEntreNiveles(3, 4));
        // Esperado: [D, E]

        System.out.println("Niveles invertidos (3 al 2): " + arbol.recorridoAnchuraEntreNiveles(3, 2));
        // Esperado: [B, C, D] (Para probar tu lógica de intercambio)

        System.out.println("Niveles fuera de rango (5 al 6): " + arbol.recorridoAnchuraEntreNiveles(5, 6));
        // Esperado: [] (Para probar que el break y límites funcionan)


        // =========================================================
        //     PRUEBAS PARA FUSIÓN DE ÁRBOLES (NUEVO)
        // =========================================================
        System.out.println("\n--- \uD83C\uDF33 PRUEBAS DE FUSIÓN DE ÁRBOLES ---");

        /* Vamos a crear el Árbol 1:
                 1
               /   \
              3     2
             /
            5
        */
        NodoArbolBinario<Integer> t1_1 = new NodoArbolBinario<>(1);
        NodoArbolBinario<Integer> t1_3 = new NodoArbolBinario<>(3);
        NodoArbolBinario<Integer> t1_2 = new NodoArbolBinario<>(2);
        NodoArbolBinario<Integer> t1_5 = new NodoArbolBinario<>(5);

        t1_1.setArbolIzq(t1_3);
        t1_1.setArbolDer(t1_2);
        t1_3.setArbolIzq(t1_5);

        ArbolBinario<Integer> arbolParaFusion1 = new ArbolBinario<>(t1_1, cmpInt);

        /* Vamos a crear el Árbol 2:
                 2
               /   \
              1     3
               \     \
                4     7
        */
        NodoArbolBinario<Integer> t2_2 = new NodoArbolBinario<>(2);
        NodoArbolBinario<Integer> t2_1 = new NodoArbolBinario<>(1);
        NodoArbolBinario<Integer> t2_3 = new NodoArbolBinario<>(3);
        NodoArbolBinario<Integer> t2_4 = new NodoArbolBinario<>(4);
        NodoArbolBinario<Integer> t2_7 = new NodoArbolBinario<>(7);

        t2_2.setArbolIzq(t2_1);
        t2_2.setArbolDer(t2_3);
        t2_1.setArbolDer(t2_4);
        t2_3.setArbolDer(t2_7);

        ArbolBinario<Integer> arbolParaFusion2 = new ArbolBinario<>(t2_2, cmpInt);

        System.out.println("Árbol 1 (Anchura): " + arbolParaFusion1.recorridoAnchura());
        // Esperado: [1, 3, 2, 5]
        System.out.println("Árbol 2 (Anchura): " + arbolParaFusion2.recorridoAnchura());
        // Esperado: [2, 1, 3, 4, 7]

        // Llamamos a tu método fusionar
        ArbolBinario<Integer> arbolFusionado = arbolParaFusion1.fusionar(arbolParaFusion2);

        /* Árbol Fusionado Esperado:
                 3  (1+2)
               /   \
          (3+1) 4     5 (2+3)
               / \     \
              5   4     7
        */
        System.out.println("Árbol Fusionado (Anchura): " + arbolFusionado.recorridoAnchura());
        // Esperado: [3, 4, 5, 5, 4, 7]
    }
}