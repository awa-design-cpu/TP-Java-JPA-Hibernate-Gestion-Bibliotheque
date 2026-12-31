package sn.etudiant.bibliotheque.service;
import jakarta.persistence.*;
import sn.etudiant.bibliotheque.config.JpaUtil;
import sn.etudiant.bibliotheque.dao.LivreDao;
import sn.etudiant.bibliotheque.entity.*;
import java.time.Year;
import java.util.List;
public class LivreService {
    private final LivreDao dao=new LivreDao();
    public void ajouter(String titre,String isbn,int annee,long auteurId){
        if(titre.isBlank()||isbn.isBlank())throw new IllegalArgumentException("Titre et ISBN obligatoires.");
        if(annee<1||annee>Year.now().getValue())throw new IllegalArgumentException("Année incorrecte.");
        EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();
        try{tx.begin();Auteur auteur=em.find(Auteur.class,auteurId);
            if(auteur==null)throw new IllegalArgumentException("Auteur introuvable.");
            Livre livre=new Livre(titre.trim(),isbn.trim(),annee,auteur);em.persist(livre);tx.commit();}
        catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}
    }
    public List<Livre> lister(){return dao.listerAvecAuteur();}
    public Livre trouver(long id){return dao.findById(id).orElseThrow(()->new IllegalArgumentException("Livre introuvable."));}
    public void modifier(long id,String titre,String isbn,int annee){
        EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();
        try{tx.begin();Livre l=em.find(Livre.class,id);if(l==null)throw new IllegalArgumentException("Livre introuvable.");
            l.setTitre(titre);l.setIsbn(isbn);l.setAnneePublication(annee);tx.commit();}
        catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}
    }
    public void supprimer(long id){
        EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();
        try{tx.begin();Livre l=em.find(Livre.class,id);if(l==null)throw new IllegalArgumentException("Livre introuvable.");
            Long nb=em.createQuery("SELECT COUNT(e) FROM Emprunt e WHERE e.livre.id=:id",Long.class).setParameter("id",id).getSingleResult();
            if(nb>0)throw new IllegalArgumentException("Suppression impossible : ce livre possède un historique d'emprunts.");
            em.remove(l);tx.commit();}
        catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}
    }
}
