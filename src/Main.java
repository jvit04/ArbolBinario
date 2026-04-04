import java.util.Comparator;
import java.util.HashMap; // No olvides esta importación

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
        System.out.println("\n--- 🏗️ PRUEBAS DE HEAP ---");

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
        System.out.println("\n--- 📍 PRUEBAS DE RECORRIDO ENTRE NIVELES ---");

        System.out.println("Niveles 1 al 2: " + arbol.recorridoAnchuraEntreNiveles(1, 2));
        System.out.println("Niveles 2 al 3: " + arbol.recorridoAnchuraEntreNiveles(2, 3));
        System.out.println("Niveles 2 al 4: " + arbol.recorridoAnchuraEntreNiveles(2, 4));
        System.out.println("Niveles 3 al 4: " + arbol.recorridoAnchuraEntreNiveles(3, 4));
        System.out.println("Niveles invertidos (3 al 2): " + arbol.recorridoAnchuraEntreNiveles(3, 2));
        System.out.println("Niveles fuera de rango (5 al 6): " + arbol.recorridoAnchuraEntreNiveles(5, 6));

        // =========================================================
        //     PRUEBAS PARA FUSIÓN DE ÁRBOLES
        // =========================================================
        System.out.println("\n--- 🌳 PRUEBAS DE FUSIÓN DE ÁRBOLES ---");

        NodoArbolBinario<Integer> t1_1 = new NodoArbolBinario<>(1);
        NodoArbolBinario<Integer> t1_3 = new NodoArbolBinario<>(3);
        NodoArbolBinario<Integer> t1_2 = new NodoArbolBinario<>(2);
        NodoArbolBinario<Integer> t1_5 = new NodoArbolBinario<>(5);

        t1_1.setArbolIzq(t1_3);
        t1_1.setArbolDer(t1_2);
        t1_3.setArbolIzq(t1_5);

        ArbolBinario<Integer> arbolParaFusion1 = new ArbolBinario<>(t1_1, cmpInt);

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
        System.out.println("Árbol 2 (Anchura): " + arbolParaFusion2.recorridoAnchura());

        ArbolBinario<Integer> arbolFusionado = arbolParaFusion1.fusionar(arbolParaFusion2);
        System.out.println("Árbol Fusionado (Anchura): " + arbolFusionado.recorridoAnchura());


        // =========================================================
        //     NUEVAS PRUEBAS PARA RECONSTRUCCIÓN DE HUFFMAN
        // =========================================================
        System.out.println("\n--- 🗺️ PRUEBAS DE RECONSTRUCCIÓN DE HUFFMAN ---");

        // 1. Creamos la tabla basada en el ejercicio
        HashMap<Character, String> tablaHuffman = new HashMap<>();
        tablaHuffman.put('a', "0");
        tablaHuffman.put('b', "111");
        tablaHuffman.put('c', "1011");
        tablaHuffman.put('d', "100");
        tablaHuffman.put('r', "110");
        tablaHuffman.put('!', "1010");

        // 2. Creamos una instancia vacía del árbol para llamar a la función
        ArbolBinario<Character> constructorHuffman = new ArbolBinario<>();

        // 3. Generamos el árbol
        ArbolBinario<Character> arbolHuffman = constructorHuffman.huffman(tablaHuffman);

        System.out.println("Recorrido en Anchura del Árbol de Huffman:");
        // Nota: Los nodos por donde solo "pasamos" (nodos internos) deberían tener
        // el comodín que programaste (ej. '*').
        // El recorrido en anchura esperado según la estructura de la imagen sería:
        // [*, a, *, *, *, d, *, r, b, !, c]
        System.out.println(arbolHuffman.recorridoAnchura());
    }
}