package sn.etudiant.bibliotheque.entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="emprunt")
public class Emprunt {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private LocalDate dateEmprunt;
    @Column(nullable=false) private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private StatutEmprunt statut;
    @Column(nullable=false, length=120) private String nomEmprunteur;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="livre_id",nullable=false) private Livre livre;

    public Emprunt() {}
    public Long getId(){return id;} public LocalDate getDateEmprunt(){return dateEmprunt;}
    public LocalDate getDateRetourPrevue(){return dateRetourPrevue;}
    public LocalDate getDateRetourEffective(){return dateRetourEffective;}
    public StatutEmprunt getStatut(){return statut;} public String getNomEmprunteur(){return nomEmprunteur;}
    public Livre getLivre(){return livre;}
    public void setDateEmprunt(LocalDate d){dateEmprunt=d;} public void setDateRetourPrevue(LocalDate d){dateRetourPrevue=d;}
    public void setDateRetourEffective(LocalDate d){dateRetourEffective=d;} public void setStatut(StatutEmprunt s){statut=s;}
    public void setNomEmprunteur(String n){nomEmprunteur=n;} public void setLivre(Livre l){livre=l;}
}
