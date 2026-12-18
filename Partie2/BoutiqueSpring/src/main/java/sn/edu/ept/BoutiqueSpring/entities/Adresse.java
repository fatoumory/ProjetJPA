package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Adresse embarquée (pas de table propre) : ses colonnes sont copiées
 * dans la table de l'entité qui l'utilise (boutique, personne).
 */
@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class Adresse {

    @Column(name = "adresse_ligne1", length = 150)
    private String ligne1;

    @Column(name = "adresse_ligne2", length = 150)
    private String ligne2;

    @Column(length = 80)
    private String quartier;

    @Column(name = "code_postal", length = 10)
    private String codePostal;

    @ManyToOne
    @JoinColumn(name = "ville_id")
    private Ville ville;
}
