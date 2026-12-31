package sn.etudiant.bibliotheque.config;
import jakarta.persistence.*;
public class JpaUtil {
    private static final EntityManagerFactory FACTORY =
        Persistence.createEntityManagerFactory("BibliothequePU");
    public static EntityManager getEntityManager(){return FACTORY.createEntityManager();}
    public static void fermer(){if(FACTORY.isOpen()) FACTORY.close();}
}
