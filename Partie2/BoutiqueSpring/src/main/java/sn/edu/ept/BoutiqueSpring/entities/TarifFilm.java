package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Conditions de location d'un film dans une boutique donnée.
 * Clé composée (@EmbeddedId + @MapsId) : un seul tarif par couple boutique/film.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "tarif_film")
public class TarifFilm {

    @EmbeddedId
    private TarifFilmId id = new TarifFilmId();

    @MapsId("boutiqueId")
    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_id")
    private Boutique boutique;

    @MapsId("filmId")
    @ManyToOne(optional = false)
    @JoinColumn(name = "film_id")
    private Film film;

    @Column(name = "prix_location", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixLocation;

    @Column(name = "duree_location_jours", nullable = false)
    private Integer dureeLocationJours;

    @Column(name = "cout_remplacement", nullable = false, precision = 10, scale = 2)
    private BigDecimal coutRemplacement;

    @Version
    private Integer version;
}
