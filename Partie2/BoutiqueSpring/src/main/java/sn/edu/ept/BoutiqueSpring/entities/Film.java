package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.edu.ept.BoutiqueSpring.entities.enums.Bonus;
import sn.edu.ept.BoutiqueSpring.entities.enums.Classification;

import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "film", indexes = @Index(name = "idx_film_titre", columnList = "titre"))
public class Film extends BaseEntity {

    @Column(nullable = false, length = 255)
    private String titre;

    @Column(length = 2000)
    private String description;

    @Column(name = "annee_sortie")
    private Integer anneeSortie;

    @Column(name = "duree_minutes")
    private Integer dureeMinutes;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Classification classification;

    @ManyToOne(optional = false)
    @JoinColumn(name = "langue_id", nullable = false)
    private Langue langue;

    @ManyToOne
    @JoinColumn(name = "langue_originale_id")
    private Langue langueOriginale;

    /** Remplace la colonne MySQL SET special_features. */
    @ElementCollection
    @CollectionTable(name = "film_bonus", joinColumns = @JoinColumn(name = "film_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "bonus", length = 20)
    private Set<Bonus> bonus = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "film_categorie",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "categorie_id"))
    private Set<Categorie> categories = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "film_acteur",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "acteur_id"))
    private Set<Acteur> acteurs = new HashSet<>();
}
