package estructuras;

// TestTablaHash.java
/**
 * Clase de pruebas para la implementación de TablaHash
 */
public class TestTablaHash {
    public static void main(String[] args) {
        System.out.println("=== TESTING TABLA HASH IMPLEMENTATION ===");
        TablaHash<String, Integer> mapa = new TablaHash<>();
        
        System.out.println("\n1. Insertando elementos...");
        mapa.put("manzana", 5);
        mapa.put("pera", 3);
        mapa.put("naranja", 8);
        mapa.put("uva", 12);
        
        mapa.mostrarEstructura();
        
        System.out.println("\n2. Actualizando 'manzana' de 5 a 10...");
        mapa.put("manzana", 10);
        System.out.println("manzana = " + mapa.get("manzana"));
        
        System.out.println("\n3. Obteniendo valores...");
        System.out.println("pera = " + mapa.get("pera"));
        System.out.println("uva = " + mapa.get("uva"));
        System.out.println("platano = " + mapa.get("platano"));
        
        System.out.println("\n4. Verificando existencia...");
        System.out.println("Existe naranja? " + mapa.containsKey("naranja"));
        System.out.println("Existe platano? " + mapa.containsKey("platano"));
        
        System.out.println("\n5. Eliminando 'pera'...");
        Integer valorEliminado = mapa.remove("pera");
        System.out.println("Valor eliminado: " + valorEliminado);
        System.out.println("Existe pera despues de eliminar? " + mapa.containsKey("pera"));
        
        System.out.println("\n6. Probando redimensionamiento...");
        
        for (int i = 0; i < 10; i++) {
            mapa.put("fruta" + i, i * 10);
        }
        
        mapa.mostrarEstructura();
        
        System.out.println("\n7. Estadisticas finales:");
        System.out.println("Tamaño: " + mapa.size());
        System.out.println("¡Todas las pruebas completadas!");
    }
}