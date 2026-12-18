package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.edu.ept.BoutiqueSpring.entities.enums.StatutLocation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Location d'un exemplaire par un client (ancien boutique.rental). */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "location")
public class Location extends BaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false)
    private Exemplaire exemplaire;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    @Column(name = "date_location", nullable = false)
    private LocalDateTime dateLocation;

    @Column(name = "date_retour_prevue", nullable = false)
    private LocalDateTime dateRetourPrevue;

    @Column(name = "date_retour")
    private LocalDateTime dateRetour;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutLocation statut = StatutLocation.EN_COURS;

    @OneToMany(mappedBy = "location")
    private List<Paiement> paiements = new ArrayList<>();
}
