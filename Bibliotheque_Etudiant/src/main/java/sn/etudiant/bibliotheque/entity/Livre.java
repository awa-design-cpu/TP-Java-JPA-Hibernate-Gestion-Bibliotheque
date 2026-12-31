package sn.etudiant.bibliotheque.entity;
import jakarta.persistence.*;

@Entity
@Table(name="livre")
public class Livre {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=150) private String titre;
    @Column(nullable=false, unique=true, length=20) private String isbn;
    @Column(nullable=false) private int anneePublication;
    @Column(nullable=false) private boolean disponible=true;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="auteur_id", nullable=false) private Auteur auteur;

    public Livre() {}
    public Livre(String titre,String isbn,int anneePublication,Auteur auteur){
        this.titre=titre;this.isbn=isbn;this.anneePublication=anneePublication;this.auteur=auteur;
    }
    public Long getId(){return id;} public String getTitre(){return titre;}
    public String getIsbn(){return isbn;} public int getAnneePublication(){return anneePublication;}
    public boolean isDisponible(){return disponible;} public Auteur getAuteur(){return auteur;}
    public void setTitre(String titre){this.titre=titre;} public void setIsbn(String isbn){this.isbn=isbn;}
    public void setAnneePublication(int annee){this.anneePublication=annee;}
    public void setDisponible(boolean disponible){this.disponible=disponible;}
    public void setAuteur(Auteur auteur){this.auteur=auteur;}
}
