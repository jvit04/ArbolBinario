public class NodoArbolBinario <E>{
    E valor;
    NodoArbolBinario<E> arbolIzq;
    NodoArbolBinario<E> arbolDer;

    public NodoArbolBinario(E valor) {
        this.valor = valor;
    }

    public E getValor() {
        return valor;
    }

    public void setValor(E valor) {
        this.valor = valor;
        this.arbolDer=null;
        this.arbolIzq=null;
    }

    public NodoArbolBinario<E> getArbolIzq() {
        return arbolIzq;
    }

    public void setArbolIzq(NodoArbolBinario<E> arbolIzq) {
        this.arbolIzq = arbolIzq;
    }

    public NodoArbolBinario<E> getArbolDer() {
        return arbolDer;
    }

    public void setArbolDer(NodoArbolBinario<E> arbolDer) {
        this.arbolDer = arbolDer;
    }

    public boolean isLeaf(){
        return arbolDer==null && arbolIzq ==null;
    }

    //todo metodo de Nodo para el metodo de Arbol Huffman
    //recibe la llave del mapa (carácter) y el estado de la cadena actual
    public void insertarNodoHuffman(Character c, String cadenaActual){
        //caso base: si la cadena esta vacía
        //termino la recursividad y asigno la letra
        if(cadenaActual.isEmpty()){
            this.setValor((E) c);
            return;
        }
        //caso transitivo: dependiendo si el primer carácter es 1 o 0
        //creo un nodo a la izquierda o derecha
        //una vez insertados, sus hijos continúan insertando la cadena
        if (cadenaActual.charAt(0)=='1'){
            if(this.arbolDer==null){
                this.setArbolDer((NodoArbolBinario<E>) new NodoArbolBinario<Object>('*'));
                this.arbolDer.insertarNodoHuffman(c,cadenaActual.substring(1));
            }
        }
        else {
            if(this.arbolIzq==null){
                this.setArbolIzq((NodoArbolBinario<E>) new NodoArbolBinario<Object>('*'));
                this.arbolIzq.insertarNodoHuffman(c,cadenaActual.substring(1));
            }
        }
    }
}

