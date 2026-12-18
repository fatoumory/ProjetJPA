package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.edu.ept.BoutiqueSpring.entities.enums.EtatExemplaire;

import java.time.LocalDate;

/** Un DVD physique (ancien stock.inventory) appartenant à une boutique. */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "exemplaire")
public class Exemplaire extends BaseEntity {

    @Column(name = "code_barre", nullable = false, unique = true, length = 30)
    private String codeBarre;

    @ManyToOne(optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EtatExemplaire etat = EtatExemplaire.DISPONIBLE;

    @Column(name = "date_acquisition")
    private LocalDate dateAcquisition;
}
