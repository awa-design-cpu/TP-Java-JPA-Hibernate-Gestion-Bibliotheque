package sn.etudiant.bibliotheque.service;
import jakarta.persistence.*;
import sn.etudiant.bibliotheque.config.JpaUtil;
import sn.etudiant.bibliotheque.dao.EmpruntDao;
import sn.etudiant.bibliotheque.entity.*;
import java.time.LocalDate;
import java.util.List;
public class EmpruntService {
    private final EmpruntDao dao=new EmpruntDao();
    public void emprunter(long livreId,String nom,LocalDate retourPrevu){
        EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();
        try{tx.begin();Livre livre=em.find(Livre.class,livreId);
            if(livre==null)throw new IllegalArgumentException("Livre introuvable.");
            if(!livre.isDisponible())throw new IllegalArgumentException("Ce livre est déjà emprunté.");
            if(retourPrevu.isBefore(LocalDate.now()))throw new IllegalArgumentException("Date de retour incorrecte.");
            Emprunt e=new Emprunt();e.setLivre(livre);e.setNomEmprunteur(nom);
            e.setDateEmprunt(LocalDate.now());e.setDateRetourPrevue(retourPrevu);e.setStatut(StatutEmprunt.EN_COURS);
            livre.setDisponible(false);em.persist(e);tx.commit();}
        catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}
    }
    public void retourner(long id){
        EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();
        try{tx.begin();Emprunt e=em.find(Emprunt.class,id);if(e==null)throw new IllegalArgumentException("Emprunt introuvable.");
            if(e.getStatut()==StatutEmprunt.RETOURNE)throw new IllegalArgumentException("Déjà retourné.");
            e.setDateRetourEffective(LocalDate.now());e.setStatut(StatutEmprunt.RETOURNE);e.getLivre().setDisponible(true);tx.commit();}
        catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}
    }
    public List<Emprunt> lister(){return dao.listerAvecLivre();}
}
