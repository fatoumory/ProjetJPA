package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.edu.ept.BoutiqueSpring.entities.enums.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Paiement d'une location (location, pénalité de retard...).
 * Le client se retrouve via la location : pas de redondance.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "paiement")
public class Paiement extends BaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal montant;

    @Column(nullable = false, length = 3)
    private String devise = "XOF";

    @Enumerated(EnumType.STRING)
    @Column(name = "mode_paiement", nullable = false, length = 20)
    private ModePaiement modePaiement;

    @Column(name = "date_paiement", nullable = false)
    private LocalDateTime datePaiement;
}
