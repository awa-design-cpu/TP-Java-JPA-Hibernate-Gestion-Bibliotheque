package sn.etudiant.bibliotheque;
import sn.etudiant.bibliotheque.config.JpaUtil;
import sn.etudiant.bibliotheque.ui.MenuPrincipal;
public class Main {
    public static void main(String[] args){
        try{new MenuPrincipal().demarrer();}
        finally{JpaUtil.fermer();}
    }
}
