package sn.etudiant.bibliotheque.service;
import sn.etudiant.bibliotheque.dao.AuteurDao;
import sn.etudiant.bibliotheque.entity.Auteur;
import java.util.List;
public class AuteurService {
    private final AuteurDao dao=new AuteurDao();
    public Auteur ajouter(String nom,String prenom,String nationalite){
        if(nom.isBlank()||prenom.isBlank())throw new IllegalArgumentException("Nom et prénom obligatoires.");
        return dao.save(new Auteur(nom.trim(),prenom.trim(),nationalite.trim()));
    }
    public List<Auteur> lister(){return dao.findAll();}
    public Auteur trouver(long id){return dao.findById(id).orElseThrow(()->new IllegalArgumentException("Auteur introuvable."));}
    public void supprimer(long id){dao.deleteById(id);}
}
