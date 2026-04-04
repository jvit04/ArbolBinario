import java.util.*;

public class ArbolBinario<E> {
    NodoArbolBinario<E> raiz;
    Comparator<E> cmp;

    public ArbolBinario() {
    }

    public ArbolBinario(NodoArbolBinario<E> raiz) {
        this.raiz = raiz;
    }

    public ArbolBinario(NodoArbolBinario<E> raiz, Comparator<E> cmp) {
        this.raiz = raiz;
        this.cmp = cmp;
    }

    public NodoArbolBinario<E> getRaiz() {
        return raiz;
    }

    public void setRaiz(NodoArbolBinario<E> raiz) {
        this.raiz = raiz;
    }

    public void add(NodoArbolBinario<E> hoja){
    raiz=null;
    }

    /**
     * Verifica si el árbol binario está vacío.
     * @return true si el árbol no tiene nodos, false en caso contrario.
     */
    public boolean isEmpty() {
        return raiz == null;
    }

public int cuantosNodos(){
        if(this.isEmpty())return 0;
        if(this.raiz.isLeaf())return 1;
       ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
       ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());
       return (1+izq.cuantosNodos() + der.cuantosNodos());
        }
    public int nivelMax(){
        if(this.isEmpty())return 0;
        if(this.raiz.isLeaf())return 1;
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());
        return (1+ Math.max(izq.nivelMax(),der.nivelMax()));
    }

    public void preOrden(){
        if(this.isEmpty())return;
        System.out.println(raiz.getValor());
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());
        izq.preOrden();
        der.preOrden();
    }

    public void enOrden(){
        if(this.isEmpty())return;
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());
        izq.enOrden();
        System.out.println(raiz.getValor());
        der.enOrden();
    }

    public void postOrden(){
        if(this.isEmpty())return;
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());
        izq.postOrden();
        der.postOrden();
        System.out.println(raiz.getValor());
    }

    /**
     * 1. Retorna los valores de los nodos que se encuentran en un nivel dado.
     * Se asume que la raíz se encuentra en el nivel 0.
     */
    public ArrayList<E> nodosEnNivel(int nivel) {
        ArrayList<E> nodosNivel = new ArrayList<>();
        if(this.isEmpty()) return nodosNivel;
        //Esta condición es clave ya que con esto puedo enviar a la lista los elementos que pertenecen al nivel.
        if(nivel==0) {
            nodosNivel.add(this.raiz.getValor());
            return nodosNivel;
        }
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());
        //recorremos el arbol primero por el lado derecho
        //usare un while donde usare la variable nivel decreciendola hasta que llegue a 0
        // o no haya nada en el nivel donde este buscando
        nivel--;
        nodosNivel.addAll(izq.nodosEnNivel(nivel));
        nodosNivel.addAll((der.nodosEnNivel(nivel)));
        return nodosNivel;
    }

    /**
     * 2. Determina si este árbol es el espejo de un árbol B.
     */
    public Boolean esEspejo(ArbolBinario<E> arbol){
//caso base con nulos
        //si ambos son nulos retornamos true
        if(this.isEmpty() && arbol.isEmpty()) return true;
        //si uno es nulo y el otro no, retornamos false
        if(this.isEmpty()&& !arbol.isEmpty() || !this.isEmpty()&& arbol.isEmpty()) return false;
//Creo arboles izquierdos y derechos para comparar

        ArbolBinario<E> izqA = new ArbolBinario<>(this.raiz.getArbolIzq(),cmp);
        ArbolBinario<E> derA = new ArbolBinario<>(this.raiz.getArbolDer(),cmp);
        ArbolBinario<E> izqB = new ArbolBinario<>(arbol.raiz.getArbolIzq(),cmp);
        ArbolBinario<E> derB = new ArbolBinario<>(arbol.raiz.getArbolDer(),cmp);

        return this.cmp.compare(this.raiz.getValor(),arbol.raiz.getValor())==0 && izqA.esEspejo(derB) && derA.esEspejo(izqB);
    }

    /**
     * 3. Retorna el número total de hojas que tiene el árbol.
     * Una hoja es un nodo sin hijos.
     */
    public int contarHojas() {
        if (this.isEmpty()) return 0;
        if (this.raiz.isLeaf()) return 1;

        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());

        return izq.contarHojas() + der.contarHojas();
    }

    /**
     * 4. Retorna el mayor valor guardado en el árbol.
     * Nota: Requiere hacer un cast a Comparable, ya que el tipo E es genérico.
     */
    @SuppressWarnings("unchecked")
    public E mayorValor() {
        if (this.isEmpty()) return null;

        E mayorValor= raiz.getValor();
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());

        E mayorIzq = izq.mayorValor();
        E mayorDer = der.mayorValor();

        if (mayorIzq != null && ((Comparable) mayorIzq).compareTo(mayorValor)>0){
            mayorValor = mayorIzq;
        }
        if (mayorDer != null && ((Comparable) mayorDer).compareTo(mayorValor)>0){
            mayorValor = mayorDer;
        }

        return mayorValor;
    }

    /**
     * 4. Retorna el mayor valor guardado en el árbol.
     * Nota: Requiere hacer un cast a Comparable, ya que el tipo E es genérico.
     */
    @SuppressWarnings("unchecked")
    public E menorValor() {
        if (this.isEmpty()) return null;

        E menorValor= raiz.getValor();
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());

        E menorIzq = izq.menorValor();
        E menorDer = der.menorValor();

        if (menorIzq != null && ((Comparable) menorIzq).compareTo(menorValor)<0){
            menorValor = menorIzq;
        }
        if (menorDer != null && ((Comparable) menorDer).compareTo(menorValor)<0){
            menorValor = menorDer;
        }

        return menorValor;
    }

    //todo metodo que reconoce si un arbol binario es de busqueda.
public boolean esArbolDeBusqueda() {
    return validarABB(this.raiz, null,null);
}
private boolean validarABB(NodoArbolBinario<E> nodo, E limiteMin, E limiteMax){
    //si llega a este punto con la recursividad significa que no
    //retorno false, es decir, es de búsqueda
    if (nodo==null) return true;

    E valorActual = nodo.getValor();

    //compara si el lado izquierdo es mayor o igual a la raiz
    if(limiteMax!=null &&((Comparable) limiteMax).compareTo(this.raiz.getValor())>=0){
        return false;
    }
    //compara si el lado derecho es menor o igual a la raiz
    if(limiteMin != null&&((Comparable) limiteMin).compareTo(this.raiz.getValor())<=0){
        return false;
    }

    //el nuevo maximo de los mínimos es el valor actual
    boolean izq = validarABB(nodo.arbolIzq,limiteMin,valorActual);
    //el nuevo minimo de los máximos es el valor actual
    boolean der =validarABB(nodo.getArbolDer(),valorActual,limiteMax);
    //comparo derecho e izquierdo.
    return izq && der;
}

//todo metodo para saber si un arbol binario esta equilibrado
    public boolean estaEquilibrado(){
        //si esta vacío, retorna true
        if(this.isEmpty()) return true;
        //si es hoja también es verdadero
        if(this.raiz.isLeaf()) return true;

        //consigo arboles del lado izquierdo y derecho
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());
// Parte recursiva le pido a los lados izquierdos y derechos que validen si están equilibrados
        boolean booleanoIzq = izq.estaEquilibrado();
        boolean booleanoDer = der.estaEquilibrado();

        //un arbol esta balanceado si la resta del nivel maximo izquierdo con el derecho es -1, 0 o 1
        //para no complicar la condición, pedí el valor absoluto, asegurando -1 y 1
        //Por tanto la condición recibe 0 o 1 si esta balanceado y un valor mayor si no.
        return Math.abs(izq.nivelMax()-der.nivelMax())<=1 && booleanoIzq && booleanoDer;
    }


    public boolean estaLLeno(){
        if(this.isEmpty()) return true;
        if(this.raiz.isLeaf()) return true;

        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());

        boolean booleanoIzq = izq.estaLLeno();
        boolean booleanoDer = der.estaLLeno();

        return this.cuantosHijos() ==2 && booleanoIzq && booleanoDer;
    }

    //Metodo para saber cuantos hijos tiene un nodo Arbol
    //Como es un arbol binario, se deberán esperar valores entre 0 a 2.
    public int cuantosHijos(){
        if(this.isEmpty()) return 0;
        if(this.raiz.isLeaf()) return 0;

        int contador =0;
        if(this.raiz.getArbolDer()!=null){
            contador++;
        }
        if(this.raiz.getArbolIzq()!=null){
            contador++;
        }
        return contador;
    }

    public boolean esHeap(boolean asc){
        // Casos base
        if (this.raiz == null || this.isEmpty()) return true;

        // 1. Revisar si la relación con el HIJO IZQUIERDO es válida
        if (this.raiz.getArbolIzq() != null) {
            int comparacion = this.cmp.compare(this.raiz.getValor(), (E)raiz.getArbolIzq().getValor());
            // Si es ascendente (Min-Heap) y la raíz es MAYOR que el hijo -> Error
            if (asc && comparacion > 0) return false;
            // Si es descendente (Max-Heap) y la raíz es MENOR que el hijo -> Error
            if (!asc && comparacion < 0) return false;
        }

        // 2. Revisar si la relación con el HIJO DERECHO es válida
        if (this.raiz.getArbolDer() != null) {
            int comparacion = this.cmp.compare(this.raiz.getValor(), (E)raiz.getArbolDer().getValor());
            if (asc && comparacion > 0) return false;
            if (!asc && comparacion < 0) return false;
        }

        // 3. Si la raíz está bien con sus hijos, delegamos la revisión hacia abajo
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq(),this.cmp);
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer(),this.cmp);

        //obtenemos n
        int n = this.cuantosNodos();

        return izq.esHeap(asc) && der.esHeap(asc) && this.identificador(this.raiz,0,n);
    }

    private boolean identificador(NodoArbolBinario<E> nodo, int indiceTeorico, int totalNodos) {
        // Caso base 1: Si llegamos a un espacio vacío, no hay problema
        if (nodo == null) return true;

        // Caso base 2: nodo en un índice que no debería existir
        if (indiceTeorico >= totalNodos) return false;

        // Calcular los índices izq y der
        int idxIzq = 2 * indiceTeorico + 1;
        int idxDer = 2 * indiceTeorico + 2;

        // Revisa recursivamente a los hijos pasándoles SUS respectivos nodos
        boolean izq = this.identificador(nodo.getArbolIzq(), idxIzq, totalNodos);
        boolean der = this.identificador(nodo.getArbolDer(), idxDer, totalNodos);

        return izq && der;
    }

    private int indiceHijoIzq(int indice, int n){
        int valor = indice*2+1;
        if (valor >= n) return -1;
        return valor;

    }

    private int indiceHijoDer(int indice, int n){
        int valor= 2*indice+2;
        if(valor>=n) return -1;
        return valor;
    }
    public ArrayList<E> transformarEnArreglo(){
        ArrayList<E> arreglo = new ArrayList<>();
        if(this.isEmpty()) return arreglo;
        arreglo.add(this.raiz.valor);
        ArbolBinario<E> izq = new ArbolBinario<>(raiz.getArbolIzq());
        ArbolBinario<E> der = new ArbolBinario<>(raiz.getArbolDer());
        arreglo.addAll(izq.transformarEnArreglo());
        arreglo.addAll(der.transformarEnArreglo());


        return arreglo;
    }
//todo crear Espejo
    public ArbolBinario<E> crearEspejo(){
//caso base: arbol vacio
        if(this.isEmpty()) return new ArbolBinario<>();
        //nodo raiz para crear el arbol espejo
        NodoArbolBinario<E> nodoEspejo = new NodoArbolBinario<>(this.raiz.valor);
        //arbol espejo que retornaré
        ArbolBinario<E> espejo = new ArbolBinario<>(nodoEspejo,cmp);

        // obtengo el lado izquierdo del arbol actual
        ArbolBinario<E> izq = new ArbolBinario<>(this.raiz.getArbolIzq());
        //ahora el derecho
        ArbolBinario<E> der = new ArbolBinario<>(this.raiz.getArbolDer());

        //Recursividad - ahora le pido a los lados izquierdos y derecho que saquen su espejo
        ArbolBinario<E> izqEspejado = izq.crearEspejo();
        ArbolBinario<E> derEspejado = der.crearEspejo();

        //Aquí es donde formo el espejo en realidad, intercambiando las posiciones de izquierda y derecha
        espejo.raiz.setArbolIzq(derEspejado.raiz);
        espejo.raiz.setArbolDer(izqEspejado.raiz);

        //retorno el espejo
        return espejo;
    }

    //todo recorridoAnchura General
    public ArrayList<E> recorridoAnchura(){
        //este recorrido se caracteriza por hacerse en una cola
        Queue<NodoArbolBinario<E>> cola = new ArrayDeque<>();
        //declaro la lista que retornaré
        ArrayList<E> lista =  new ArrayList<>();
        //añado la raíz a la cola
        cola.add(this.getRaiz());
        //proceso iterativo, se repite hasta que la lista este vacía.
        while(!cola.isEmpty()){
            //retiro el ultimo elemento de la cola
            NodoArbolBinario<E> nodo= cola.poll();
            //si no es nulo lo agrego a la lista
            if (nodo!=null){
                lista.add(nodo.getValor());
            }
            //si sus lados izquierdos y derechos tampoco son nulos, los agrego tambien a la lista.
            if(nodo.arbolIzq!=null){
                cola.add(nodo.getArbolIzq());
            }
            if(nodo.arbolDer!=null){
                cola.add(nodo.getArbolDer());
            }
        }
        //retorno la lista
        return lista;
    }

    //todo ahora si este es el recorridoAnchura del examen, la unica diferencia es que es entre niveles enteros
    //es decir, si pongo 2 y 4, seran todos los nodos que esten exclusivamente en esos niveles
    public ArrayList<E> recorridoAnchuraEntreNiveles(int nivel1, int nivel2){
        //lista que retorno
        ArrayList<E> lista =  new ArrayList<>();
        //caso base: si esta vacio el arbol retorno una lista vacía
        if(this.getRaiz() ==null){
            return lista;
        }

        //cola necesaria para el recorrido
        Queue<NodoArbolBinario<E>> cola = new ArrayDeque<>();

        //Nos aseguramos que no esten escritos al revés los niveles, en un examen, no creo que sea estrictamente necesario
        if(nivel1>nivel2){
            int aux = nivel1;
            nivel1=nivel2;
            nivel2=aux;
        }

        //Empezamos obteniendo el nivel 1
        int nivelActual=1;
        //se añade el nivel 1 a la cola
        cola.add(this.getRaiz());

        //proceso iterativo que se repite hasta que la cola este vacía
        while(!cola.isEmpty()){
            //pregunto cuantos nodos hay en este nivel.
            //lo puedo saber con el tamaño de la cola
            int nodosEnNivelActual=cola.size();

            //caso base para no repetir innecesariamente, me lo sugirió la IA mientras estudiaba con ella, no creo que sea necesario para el examen
            if(nivelActual>nivel2) break;

            //bucle for para retirar todos los nodos del nivel actual
            for (int i = 0; i < nodosEnNivelActual; i++) {
                //retiro el nodo
                NodoArbolBinario<E> nodo= cola.poll();

                //lo que nos interesa, como pide que sean nodos en ciertos niveles
                //es necesario preguntar que el nivel en el que estamos este entre los rangos solicitados
                if(nivelActual>=nivel1&&nivelActual<=nivel2){
                        lista.add(nodo.getValor());
                }

                //agrego a la cola en cambio los hijos del nodo
                    if(nodo.arbolIzq!=null){
                        cola.add(nodo.getArbolIzq());
                    }
                    if(nodo.arbolDer!=null){
                        cola.add(nodo.getArbolDer());
                    }


            }
            //autoincremento el nivel actual
            nivelActual++;

        }
        //retorno la lista
        return lista;
    }

    //todo fusion de arboles
    public ArbolBinario<Integer> fusionar(ArbolBinario<Integer> arbol2){
        //caso base: ambas raíces vacías
        if(this.isEmpty() && arbol2.isEmpty())return new ArbolBinario<>();
        //caso base: this vacio o arbol2 vacio
        if(this.isEmpty()) return arbol2;
        if(arbol2.isEmpty())return (ArbolBinario<Integer>) this;

        //hago de una vez casteo del arbol actual a Integer
        ArbolBinario<Integer> arbol1 = (ArbolBinario<Integer>) this;
        //en caso que haya superposición obtengo el arbolfusionado con la raíz sumada.
        ArbolBinario<Integer> arbolFusionado = getSuperposicion(arbol2, arbol1);

        //Creo el campo para la recursividad
        ArbolBinario<Integer> arbolIzq1 = new ArbolBinario<>(arbol1.raiz.arbolIzq);
        ArbolBinario<Integer> arbolDer1 = new ArbolBinario<>(arbol1.raiz.arbolDer);

        ArbolBinario<Integer> arbolIzq2 = new ArbolBinario<>(arbol2.raiz.arbolIzq);
        ArbolBinario<Integer> arbolDer2 = new ArbolBinario<>(arbol2.raiz.arbolDer);

        //aplico lo mismo para arbol derecho e izquierdo
        arbolFusionado.raiz.setArbolIzq(arbolIzq1.fusionar(arbolIzq2).raiz);
        arbolFusionado.raiz.setArbolDer(arbolDer1.fusionar(arbolDer2).raiz);

        //retorno el arbolFusionado
       return arbolFusionado;

    }
    //metodo que se encarga de fusionar raíces enteras
    private static ArbolBinario<Integer> getSuperposicion(ArbolBinario<Integer> arbol2, ArbolBinario<Integer> arbol1) {
        ArbolBinario<Integer> arbolFusionado = new ArbolBinario<>();
        arbolFusionado.setRaiz(new NodoArbolBinario<>(arbol1.raiz.valor+ arbol2.raiz.valor));
        return arbolFusionado;
    }

    public ArbolBinario<Character> huffman(HashMap<Character, String> tabla){
        //caso baso: mapa vacío
        if(tabla.isEmpty()) return new ArbolBinario<>();
        //arbol huffman que voy a devolver
        ArbolBinario<Character> huffman = new ArbolBinario<>(new NodoArbolBinario<>('*'));
        //debo recorrer el mapa para ir obteniendo lo valores que necesito
        for (Character character:tabla.keySet()){
            //cree un metodo a nivel de nodo que se encargue directamente de
            //crear el nodo huffman de manera recursiva.
            huffman.raiz.insertarNodoHuffman(character,tabla.get(character));
        }
        return huffman;
    }

}




