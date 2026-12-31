package sn.etudiant.bibliotheque.dao;
import java.util.List;
import java.util.Optional;
public interface GenericDao<T, ID> {
    T save(T objet);
    Optional<T> findById(ID id);
    List<T> findAll();
    T update(T objet);
    void deleteById(ID id);
}
