package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Un client peut louer dans n'importe quelle boutique ;
 * boutiqueInscription indique seulement où il s'est inscrit.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "client")
@DiscriminatorValue("CLIENT")
public class Client extends Personne {

    @Column(name = "numero_carte", nullable = false, unique = true, length = 20)
    private String numeroCarte;

    @Column(name = "date_inscription", nullable = false)
    private LocalDate dateInscription;

    @Column(nullable = false)
    private Boolean actif = true;

    @ManyToOne
    @JoinColumn(name = "boutique_inscription_id")
    private Boutique boutiqueInscription;
}
