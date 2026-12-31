package sn.etudiant.bibliotheque.dao;
import jakarta.persistence.*;
import sn.etudiant.bibliotheque.config.JpaUtil;
import sn.etudiant.bibliotheque.entity.Emprunt;
import java.util.List;
public class EmpruntDao extends JpaGenericDao<Emprunt,Long>{
    public EmpruntDao(){super(Emprunt.class);}
    public List<Emprunt> listerAvecLivre(){
        EntityManager em=JpaUtil.getEntityManager();
        try{return em.createQuery("SELECT e FROM Emprunt e JOIN FETCH e.livre ORDER BY e.id",Emprunt.class).getResultList();}
        finally{em.close();}
    }
}
