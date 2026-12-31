package sn.etudiant.bibliotheque.dao;
import jakarta.persistence.*;
import sn.etudiant.bibliotheque.config.JpaUtil;
import sn.etudiant.bibliotheque.entity.Livre;
import java.util.List;

public class LivreDao extends JpaGenericDao<Livre,Long>{
    public LivreDao(){super(Livre.class);}
    public List<Livre> listerAvecAuteur(){
        EntityManager em=JpaUtil.getEntityManager();
        try{return em.createQuery("SELECT l FROM Livre l JOIN FETCH l.auteur ORDER BY l.titre",Livre.class).getResultList();}
        finally{em.close();}
    }
}
