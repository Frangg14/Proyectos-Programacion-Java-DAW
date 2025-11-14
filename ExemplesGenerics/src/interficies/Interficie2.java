package interficies;

import java.util.ArrayList;


// I si totes les taules no tenen el mateix tipus de dada per al seu identificador?
public interface Interficie2<T,K> {
    // Obté tots els objectes de la colecció o taula BD
    ArrayList<T> getAll();
    // Obté només un objecte a partir del seu "id"
    T getById(K id);
    // Elimina de la colecció o taula BD l'element o
    void eliminar(T element);
    // Retorna l'element eliminat de la colecció, que troba a partir del seu "id"
    T eliminarPerId(K id); 
    // Actualitza un element de la colecció o BD retornant la versio antiga de l'element.
    T actualitzar(T element);
    
}
