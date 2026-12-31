package sn.etudiant.bibliotheque.ui;
import sn.etudiant.bibliotheque.entity.*;
import sn.etudiant.bibliotheque.service.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private final Scanner sc=new Scanner(System.in);
    private final AuteurService auteurs=new AuteurService();
    private final LivreService livres=new LivreService();
    private final EmpruntService emprunts=new EmpruntService();

    public void demarrer(){
        int choix;
        do{
            System.out.println("\n===== BIBLIOTHEQUE =====");
            System.out.println("1. Ajouter un auteur\n2. Lister les auteurs\n3. Ajouter un livre");
            System.out.println("4. Lister les livres\n5. Modifier un livre\n6. Supprimer un livre");
            System.out.println("7. Enregistrer un emprunt\n8. Lister les emprunts\n9. Enregistrer un retour\n0. Quitter");
            choix=entier("Votre choix : ");
            try{
                switch(choix){
                    case 1 -> ajouterAuteur();
                    case 2 -> auteurs.lister().forEach(System.out::println);
                    case 3 -> ajouterLivre();
                    case 4 -> afficherLivres();
                    case 5 -> modifierLivre();
                    case 6 -> livres.supprimer(entier("ID du livre : "));
                    case 7 -> ajouterEmprunt();
                    case 8 -> afficherEmprunts();
                    case 9 -> emprunts.retourner(entier("ID de l'emprunt : "));
                    case 0 -> System.out.println("Au revoir !");
                    default -> System.out.println("Choix invalide.");
                }
            }catch(Exception e){System.out.println("Erreur : "+e.getMessage());}
        }while(choix!=0);
    }
    private void ajouterAuteur(){
        System.out.print("Nom : ");String nom=sc.nextLine();
        System.out.print("Prénom : ");String prenom=sc.nextLine();
        System.out.print("Nationalité : ");String nat=sc.nextLine();
        Auteur a=auteurs.ajouter(nom,prenom,nat);System.out.println("Auteur ajouté, ID = "+a.getId());
    }
    private void ajouterLivre(){
        System.out.print("Titre : ");String titre=sc.nextLine();
        System.out.print("ISBN : ");String isbn=sc.nextLine();
        int annee=entier("Année de publication : ");
        auteurs.lister().forEach(System.out::println);
        long id=entier("ID de l'auteur : ");livres.ajouter(titre,isbn,annee,id);
        System.out.println("Livre ajouté.");
    }
    private void afficherLivres(){
        for(Livre l:livres.lister())
            System.out.println(l.getId()+" | "+l.getTitre()+" | ISBN "+l.getIsbn()+" | "+l.getAnneePublication()
                    +" | Auteur : "+l.getAuteur().getPrenom()+" "+l.getAuteur().getNom()
                    +" | "+(l.isDisponible()?"Disponible":"Emprunté"));
    }
    private void modifierLivre(){
        long id=entier("ID du livre : ");Livre l=livres.trouver(id);
        System.out.print("Nouveau titre ("+l.getTitre()+") : ");String titre=sc.nextLine();
        System.out.print("Nouvel ISBN ("+l.getIsbn()+") : ");String isbn=sc.nextLine();
        int annee=entier("Nouvelle année : ");livres.modifier(id,titre,isbn,annee);System.out.println("Livre modifié.");
    }
    private void ajouterEmprunt(){
        afficherLivres();long id=entier("ID du livre à emprunter : ");
        System.out.print("Nom de l'emprunteur : ");String nom=sc.nextLine();
        System.out.print("Date de retour prévue (AAAA-MM-JJ) : ");LocalDate date=LocalDate.parse(sc.nextLine());
        emprunts.emprunter(id,nom,date);System.out.println("Emprunt enregistré.");
    }
    private void afficherEmprunts(){
        List<Emprunt> liste=emprunts.lister();
        for(Emprunt e:liste)System.out.println(e.getId()+" | "+e.getLivre().getTitre()+" | "+e.getNomEmprunteur()
                +" | "+e.getDateEmprunt()+" | retour prévu : "+e.getDateRetourPrevue()+" | "+e.getStatut());
    }
    private int entier(String message){return (int)lireLong(message);}
    private long lireLong(String message){while(true){try{System.out.print(message);return Long.parseLong(sc.nextLine());}
        catch(NumberFormatException e){System.out.println("Veuillez saisir un nombre.");}}}
}
