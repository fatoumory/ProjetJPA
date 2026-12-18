package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.edu.ept.BoutiqueSpring.entities.enums.RoleEmploye;

import java.time.LocalDate;

/**
 * Un employé travaille dans une boutique avec un rôle, sur une période.
 * Remplace store.manager_staff_id et staff.store_id de l'ancien modèle :
 * un employé peut changer de boutique ou gérer plusieurs boutiques.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "affectation")
public class Affectation extends BaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoleEmploye role;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    /** null = affectation en cours. */
    @Column(name = "date_fin")
    private LocalDate dateFin;
}
