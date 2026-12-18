package sn.edu.ept.BoutiqueSpring.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import sn.edu.ept.BoutiqueSpring.entities.*;
import sn.edu.ept.BoutiqueSpring.entities.enums.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Jeu d'essai : deux boutiques (Dakar et Thiès) qui partagent le même
 * catalogue, avec un prix différent pour le même film et une gérante
 * affectée aux deux boutiques.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public void run(String... args) {
        // Avec ddl-auto: update, les données restent d'un lancement à l'autre
        Long nb = em.createQuery("SELECT COUNT(b) FROM Boutique b", Long.class).getSingleResult();
        if (nb > 0) {
            System.out.println(">>> Données déjà présentes, initialisation ignorée");
            return;
        }

        Pays senegal = new Pays();
        senegal.setCodeIso("SN");
        senegal.setNom("Sénégal");
        em.persist(senegal);

        Ville dakar = ville("Dakar", senegal);
        Ville thies = ville("Thiès", senegal);

        Boutique bDakar = boutique("DKR-01", "DVD Shop Plateau", dakar);
        Boutique bThies = boutique("THS-01", "DVD Shop Thiès", thies);

        Langue francais = new Langue();
        francais.setCode("fr");
        francais.setNom("Français");
        em.persist(francais);

        Categorie drame = new Categorie();
        drame.setNom("Drame");
        em.persist(drame);

        Acteur acteur = new Acteur();
        acteur.setPrenom("Mbissine Thérèse");
        acteur.setNom("Diop");
        em.persist(acteur);

        Film film = new Film();
        film.setTitre("La Noire de...");
        film.setAnneeSortie(1966);
        film.setDureeMinutes(65);
        film.setClassification(Classification.PG_13);
        film.setLangue(francais);
        film.getBonus().add(Bonus.COMMENTAIRES);
        film.getCategories().add(drame);
        film.getActeurs().add(acteur);
        acteur.getFilms().add(film);
        em.persist(film);

        // Même film, deux prix différents selon la boutique
        tarif(bDakar, film, "1500.00");
        tarif(bThies, film, "1000.00");

        exemplaire("DKR-0001", film, bDakar);
        exemplaire("THS-0001", film, bThies);

        Employe gerant = new Employe();
        gerant.setPrenom("Aminata");
        gerant.setNom("Diagne");
        gerant.setEmail("adiagne@boutique.sn");
        gerant.setLogin("adiagne");
        gerant.setMotDePasse("$2a$10$exempleDeHashBcryptNonUtilisableEnProduction");
        em.persist(gerant);

        // La même employée gère les deux boutiques
        affecter(gerant, bDakar, RoleEmploye.GERANT);
        affecter(gerant, bThies, RoleEmploye.GERANT);

        Client client = new Client();
        client.setPrenom("Abdou");
        client.setNom("Fall");
        client.setEmail("afall@mail.sn");
        client.setNumeroCarte("C-000001");
        client.setDateInscription(LocalDate.now());
        client.setBoutiqueInscription(bDakar);
        em.persist(client);

        System.out.println(">>> Jeu d'essai BoutiqueSpring créé");
    }

    private Ville ville(String nom, Pays pays) {
        Ville v = new Ville();
        v.setNom(nom);
        v.setPays(pays);
        em.persist(v);
        return v;
    }

    private Boutique boutique(String code, String nom, Ville ville) {
        Adresse a = new Adresse();
        a.setLigne1("Avenue principale");
        a.setVille(ville);
        Boutique b = new Boutique();
        b.setCode(code);
        b.setNom(nom);
        b.setAdresse(a);
        em.persist(b);
        return b;
    }

    private void tarif(Boutique b, Film f, String prix) {
        TarifFilm t = new TarifFilm();
        t.setBoutique(b);
        t.setFilm(f);
        t.setPrixLocation(new BigDecimal(prix));
        t.setDureeLocationJours(3);
        t.setCoutRemplacement(new BigDecimal("10000.00"));
        em.persist(t);
    }

    private void exemplaire(String code, Film f, Boutique b) {
        Exemplaire e = new Exemplaire();
        e.setCodeBarre(code);
        e.setFilm(f);
        e.setBoutique(b);
        e.setDateAcquisition(LocalDate.now());
        em.persist(e);
    }

    private void affecter(Employe e, Boutique b, RoleEmploye role) {
        Affectation a = new Affectation();
        a.setEmploye(e);
        a.setBoutique(b);
        a.setRole(role);
        a.setDateDebut(LocalDate.now());
        em.persist(a);
    }
}