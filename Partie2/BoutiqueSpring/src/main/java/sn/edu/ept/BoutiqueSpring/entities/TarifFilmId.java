package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

/** Clé composée (boutique, film) de TarifFilm. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class TarifFilmId implements Serializable {

    @Column(name = "boutique_id")
    private Long boutiqueId;

    @Column(name = "film_id")
    private Long filmId;
}
