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
}

