package interficies;

import java.util.ArrayList;

public interface Interficie1<T> {
    // Obté tots els objectes de la colecció o taula BD
    ArrayList<T> getAll();
    // Obté només un objecte a partir del seu "id"
    T getById(int id);
    // Elimina de la colecció o taula BD l'element o
    void eliminar(T element); /* Es podria com a default? */
    // Retorna l'element eliminat de la colecció, que troba a partir del seu "id"
    T eliminarPerId(int id); /* Es podria com a default? */
    // Actualitza un element de la colecció o BD retornant la versio antiga de l'element.
    T actualitzar(T element);
    
  
}
