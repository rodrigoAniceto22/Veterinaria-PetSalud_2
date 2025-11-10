package util;

import java.util.*;

/**
 * Clase de utilidades para manejo de listas y colecciones
 * Veterinaria PetSalud
 */
public class Lista {
    
    /**
     * Verificar si una lista está vacía o es nula
     */
    public static <T> boolean esVacia(List<T> lista) {
        return lista == null || lista.isEmpty();
    }
    
    /**
     * Obtener el tamaño de una lista (0 si es nula)
     */
    public static <T> int obtenerTamanio(List<T> lista) {
        return lista == null ? 0 : lista.size();
    }
    
    /**
     * Convertir lista a array de forma segura
     */
    @SuppressWarnings("unchecked")
    public static <T> T[] convertirAArray(List<T> lista, Class<T> clazz) {
        if (esVacia(lista)) {
            return (T[]) java.lang.reflect.Array.newInstance(clazz, 0);
        }
        T[] array = (T[]) java.lang.reflect.Array.newInstance(clazz, lista.size());
        return lista.toArray(array);
    }
    
    /**
     * Filtrar lista por un criterio
     */
    public static <T> List<T> filtrar(List<T> lista, Predicado<T> predicado) {
        if (esVacia(lista)) {
            return new ArrayList<>();
        }
        
        List<T> resultado = new ArrayList<>();
        for (T elemento : lista) {
            if (predicado.evaluar(elemento)) {
                resultado.add(elemento);
            }
        }
        return resultado;
    }
    
    /**
     * Buscar el primer elemento que cumpla una condición
     */
    public static <T> T buscarPrimero(List<T> lista, Predicado<T> predicado) {
        if (esVacia(lista)) {
            return null;
        }
        
        for (T elemento : lista) {
            if (predicado.evaluar(elemento)) {
                return elemento;
            }
        }
        return null;
    }
    
    /**
     * Ordenar lista por un comparador
     */
    public static <T> void ordenar(List<T> lista, Comparator<T> comparador) {
        if (!esVacia(lista)) {
            Collections.sort(lista, comparador);
        }
    }
    
    /**
     * Obtener sublista de forma segura
     */
    public static <T> List<T> obtenerSubLista(List<T> lista, int desde, int hasta) {
        if (esVacia(lista)) {
            return new ArrayList<>();
        }
        
        int tamanio = lista.size();
        desde = Math.max(0, Math.min(desde, tamanio));
        hasta = Math.max(desde, Math.min(hasta, tamanio));
        
        return new ArrayList<>(lista.subList(desde, hasta));
    }
    
    /**
     * Paginar una lista
     */
    public static <T> List<T> paginar(List<T> lista, int pagina, int elementosPorPagina) {
        if (esVacia(lista) || pagina < 1 || elementosPorPagina < 1) {
            return new ArrayList<>();
        }
        
        int desde = (pagina - 1) * elementosPorPagina;
        int hasta = desde + elementosPorPagina;
        
        return obtenerSubLista(lista, desde, hasta);
    }
    
    /**
     * Calcular número total de páginas
     */
    public static <T> int calcularTotalPaginas(List<T> lista, int elementosPorPagina) {
        if (esVacia(lista) || elementosPorPagina < 1) {
            return 0;
        }
        
        return (int) Math.ceil((double) lista.size() / elementosPorPagina);
    }
    
    /**
     * Convertir lista a String separado por comas
     */
    public static <T> String unir(List<T> lista, String separador) {
        if (esVacia(lista)) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lista.size(); i++) {
            sb.append(lista.get(i));
            if (i < lista.size() - 1) {
                sb.append(separador);
            }
        }
        return sb.toString();
    }
    
    /**
     * Eliminar duplicados de una lista
     */
    public static <T> List<T> eliminarDuplicados(List<T> lista) {
        if (esVacia(lista)) {
            return new ArrayList<>();
        }
        
        return new ArrayList<>(new LinkedHashSet<>(lista));
    }
    
    /**
     * Verificar si una lista contiene un elemento
     */
    public static <T> boolean contiene(List<T> lista, T elemento) {
        return !esVacia(lista) && lista.contains(elemento);
    }
    
    /**
     * Interface funcional para predicados (Java 7 compatible)
     */
    public interface Predicado<T> {
        boolean evaluar(T elemento);
    }
    
    /**
     * Ejemplo de uso
     */
    public static void main(String[] args) {
        // Crear lista de prueba
        List<String> nombres = Arrays.asList("Max", "Luna", "Rocky", "Bella", "Max");
        
        System.out.println("Lista original: " + unir(nombres, ", "));
        System.out.println("Tamaño: " + obtenerTamanio(nombres));
        System.out.println("¿Está vacía?: " + esVacia(nombres));
        
        // Eliminar duplicados
        List<String> sinDuplicados = eliminarDuplicados(nombres);
        System.out.println("Sin duplicados: " + unir(sinDuplicados, ", "));
        
        // Paginar
        List<String> pagina1 = paginar(nombres, 1, 2);
        System.out.println("Página 1 (2 por página): " + unir(pagina1, ", "));
        
        // Total de páginas
        int totalPaginas = calcularTotalPaginas(nombres, 2);
        System.out.println("Total de páginas: " + totalPaginas);
    }
}