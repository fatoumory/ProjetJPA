package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;


public class ListActeur {

    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("TestJpaPU");
             EntityManager em = emf.createEntityManager()) {

            TypedQuery<Actor> query = em.createQuery(
                    "SELECT a FROM Actor a ORDER BY a.lastName, a.firstName", Actor.class);
            List<Actor> acteurs = query.getResultList();

            System.out.println("=================================================");
            System.out.printf("%-6s %-20s %-20s%n", "ID", "PRENOM", "NOM");
            System.out.println("=================================================");
            for (Actor a : acteurs) {
                System.out.printf("%-6d %-20s %-20s%n", a.getId(), a.getFirstName(), a.getLastName());
            }
            System.out.println("=================================================");
            System.out.println("Nombre d'acteurs : " + acteurs.size());
        }
    }
}