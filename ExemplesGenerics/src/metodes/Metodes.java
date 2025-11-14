package metodes;

public class Metodes {

    public static <T> void imprimir(T element) {
        System.out.println(element);
    }

    /* El següent codi no funciona. No tots els tipus tenen l'operador +
    public static <T1, T2> void imprimir(T1 element1, T2 element2){
        System.out.println(element1 + element2);
    }
     */
    
    // En este cas limitem els tipus a "Number" o els seus derivats, per això podem accedir als mètodes de "Number"
    public static <T1 extends Number, T2 extends Number> void imprimir(T1 element1, T2 element2) {
        System.out.println(element1.doubleValue() + element2.doubleValue());
    }
    
    // Funció que donat array d'elements retorna el primer element de l'array
    public static <T> T elPrimer(T[] elements){
        if(elements == null || elements.length == 0) return null;
        return elements[0];
        
    }

}
