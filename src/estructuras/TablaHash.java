package estructuras;

import java.util.LinkedList;

/**
 * Implementación de tabla hash con encadenamiento separado.
 * Soporta tipos genéricos y redimensionamiento dinámico.
 * 
 * El factor de carga máximo es 0.75, tras lo cual se duplica
 * la capacidad automáticamente.
 *
 * @param <K> Tipo de las claves
 * @param <V> Tipo de los valores
 * @author Daniel Torres 00000269541
 * @version 1.0
 */
public class TablaHash<K, V> implements Diccionario<K, V> {

    /**
     * Clase interna que almacena un par clave-valor
     */
    private class Nodo<K, V> {
        K key;
        V value;
        
        /**
         * Constructor del nodo
         * @param key La clave del elemento
         * @param value El valor asociado a la clave
         */
        public Nodo(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    
    private LinkedList<Nodo<K, V>>[] tabla;
    private int size;
    private int capacidad;
    private static final double FACTOR_CARGA_MAX = 0.75;

    /**
     * Constructor por defecto
     * Inicializa la tabla con capacidad 11 (número primo)
     */
    @SuppressWarnings("unchecked")
    public TablaHash() {
        this.capacidad = 11;
        this.tabla = new LinkedList[capacidad];
        this.size = 0;
        for (int i = 0; i < capacidad; i++) {
            tabla[i] = new LinkedList<>();
        }
    }

    /**
     * Calcula el índice en el arreglo para una clave dada.
     * Maneja correctamente valores negativos del hashCode.
     *
     * @param key La clave a hashear
     * @return Índice válido en el rango [0, capacidad-1]
     */
    private int hash(K key) {
        if (key == null) {
            throw new NullPointerException("La clave no puede ser null");
        }
        return (key.hashCode() & 0x7fffffff) % capacidad;
    }

    /**
     * Inserta un par clave-valor en la tabla hash.
     * Si la clave ya existe, actualiza su valor.
     * Verifica automáticamente el factor de carga y redimensiona si es necesario.
     *
     * Complejidad: O(1) promedio, O(n) si se requiere resize.
     *
     * @param key La clave única del elemento (no puede ser null)
     * @param value El valor asociado a la clave
     * @throws NullPointerException si key es null
     */
    @Override
    public void put(K key, V value) {
        if (key == null) {
            throw new NullPointerException("La clave no puede ser null");
        }

        int indice = hash(key);
        LinkedList<Nodo<K, V>> lista = tabla[indice];
        for (Nodo<K, V> nodo : lista) {
            if (nodo.key.equals(key)) {
                nodo.value = value;
                return;
            }
        }
        
        lista.add(new Nodo<>(key, value));
        size++;
        
        double factorCarga = (double) size / capacidad;
        if (factorCarga >= FACTOR_CARGA_MAX) {
            resize();
        }
    }

    /**
     * Recupera el valor asociado a una clave.
     *
     * Complejidad: O(1) promedio.
     *
     * @param key La clave a buscar
     * @return El valor asociado, o null si no existe
     */
    @Override
    public V get(K key) {
        if (key == null) {
            return null;
        }

        int indice = hash(key);
        LinkedList<Nodo<K, V>> lista = tabla[indice];

        for (Nodo<K, V> nodo : lista) {
            if (nodo.key.equals(key)) {
                return nodo.value;
            }
        }
        return null;
    }

    /**
     * Elimina un par clave-valor de la tabla.
     *
     * @param key La clave del elemento a eliminar
     * @return El valor eliminado, o null si la clave no existe
     */
    @Override
    public V remove(K key) {
        if (key == null) {
            return null;
        }

        int indice = hash(key);
        LinkedList<Nodo<K, V>> lista = tabla[indice];
        
        var iterador = lista.iterator();
        while (iterador.hasNext()) {
            Nodo<K, V> nodo = iterador.next();
            if (nodo.key.equals(key)) {
                V valorEliminado = nodo.value;
                iterador.remove();
                size--;
                return valorEliminado;
            }
        }
        return null;
    }

    /**
     * Verifica si una clave existe en la tabla.
     *
     * @param key La clave a verificar
     * @return true si existe, false en caso contrario
     */
    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    /**
     * Retorna la cantidad de elementos almacenados.
     *
     * @return El tamaño actual de la tabla
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Redimensiona la tabla hash cuando el factor de carga supera el umbral.
     * Duplica la capacidad y reubica todos los elementos.
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        LinkedList<Nodo<K, V>>[] tablaVieja = tabla;
        capacidad = capacidad * 2;
        tabla = new LinkedList[capacidad];
        
        for (int i = 0; i < capacidad; i++) {
            tabla[i] = new LinkedList<>();
        }
        
        size = 0;
        for (LinkedList<Nodo<K, V>> bucket : tablaVieja) {
            for (Nodo<K, V> nodo : bucket) {
                put(nodo.key, nodo.value);
            }
        }
    }

    /**
     * Método auxiliar para debugging - muestra la estructura interna
     */
    public void mostrarEstructura() {
        System.out.println("=== Estructura de la Tabla Hash ===");
        System.out.println("Capacidad: " + capacidad + ", Elementos: " + size);
        System.out.println("Factor de carga: " + (double) size / capacidad);
        
        for (int i = 0; i < capacidad; i++) {
            System.out.print("Bucket " + i + ": ");
            if (tabla[i].isEmpty()) {
                System.out.println("[]");
            } else {
                for (Nodo<K, V> nodo : tabla[i]) {
                    System.out.print("[" + nodo.key + "=" + nodo.value + "] -> ");
                }
                System.out.println("NULL");
            }
        }
        System.out.println("===================================");
    }
}