package sn.etudiant.bibliotheque.entity;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="auteur")
public class Auteur {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=80) private String nom;
    @Column(nullable=false, length=80) private String prenom;
    @Column(length=60) private String nationalite;
    @OneToMany(mappedBy="auteur") private List<Livre> livres = new ArrayList<>();

    public Auteur() {}
    public Auteur(String nom, String prenom, String nationalite) {
        this.nom=nom; this.prenom=prenom; this.nationalite=nationalite;
    }
    public Long getId(){return id;} public String getNom(){return nom;}
    public String getPrenom(){return prenom;} public String getNationalite(){return nationalite;}
    public List<Livre> getLivres(){return livres;}
    public void setNom(String nom){this.nom=nom;} public void setPrenom(String prenom){this.prenom=prenom;}
    public void setNationalite(String nationalite){this.nationalite=nationalite;}
    @Override public String toString(){return id+" - "+prenom+" "+nom+" ("+nationalite+")";}
}
