package interficies;

import dto.TaulaBD;
import java.util.ArrayList;

/**
 *
 * @author jmas
 * @param <T> Taula de la BD
 */
// Per a donar resposta a la pregunta de la I1
public interface Interficie3<T extends TaulaBD> {

    // Obté tots els objectes de la colecció o taula BD
    ArrayList<T> getAll();

    // Obté només un objecte a partir del seu "id"
    T getById(int id);

    // Elimina de la colecció o taula BD l'element o
    default void eliminar(T element) {
        if (element != null) {
            eliminarPerId(element.getId());
        }
    }

    // Retorna l'element eliminat de la colecció, que troba a partir del seu "id"
    default T eliminarPerId(int id) {
        T aux = getById(id);
        if (aux != null) {
             String sql = "DELETE FROM " + aux.getNomTaula() + " WHERE id=" + id;
             // Instruccions per executar la sentència SQL
        } 
        return aux;
    }

    // Actualitza un element de la colecció o BD retornant la versio antiga de l'element.
    T actualitzar(T element);
}
