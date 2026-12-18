package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "ville",
       uniqueConstraints = @UniqueConstraint(columnNames = {"nom", "pays_id"}))
public class Ville extends BaseEntity {

    @Column(nullable = false, length = 80)
    private String nom;

    @ManyToOne(optional = false)
    @JoinColumn(name = "pays_id", nullable = false)
    private Pays pays;
}
