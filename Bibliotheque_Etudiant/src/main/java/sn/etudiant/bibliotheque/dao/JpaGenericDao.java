package sn.etudiant.bibliotheque.dao;
import jakarta.persistence.*;
import sn.etudiant.bibliotheque.config.JpaUtil;
import java.util.*;

public class JpaGenericDao<T, ID> implements GenericDao<T, ID> {
    private final Class<T> type;
    public JpaGenericDao(Class<T> type){this.type=type;}
    public T save(T objet){
        EntityManager em=JpaUtil.getEntityManager(); EntityTransaction tx=em.getTransaction();
        try{tx.begin();em.persist(objet);tx.commit();return objet;}
        catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;} finally{em.close();}
    }
    public Optional<T> findById(ID id){
        EntityManager em=JpaUtil.getEntityManager();
        try{return Optional.ofNullable(em.find(type,id));}finally{em.close();}
    }
    public List<T> findAll(){
        EntityManager em=JpaUtil.getEntityManager();
        try{return em.createQuery("SELECT x FROM "+type.getSimpleName()+" x",type).getResultList();}
        finally{em.close();}
    }
    public T update(T objet){
        EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();
        try{tx.begin();T resultat=em.merge(objet);tx.commit();return resultat;}
        catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}
    }
    public void deleteById(ID id){
        EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();
        try{tx.begin();T objet=em.find(type,id);if(objet==null)throw new IllegalArgumentException("Identifiant introuvable");
            em.remove(objet);tx.commit();}
        catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}
    }
}
