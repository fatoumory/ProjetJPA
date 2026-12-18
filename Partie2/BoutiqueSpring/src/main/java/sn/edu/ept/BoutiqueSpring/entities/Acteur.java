package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "acteur", indexes = @Index(name = "idx_acteur_nom", columnList = "nom"))
public class Acteur extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String prenom;

    @Column(nullable = false, length = 60)
    private String nom;

    /** Côté inverse de la relation n-p ; le propriétaire est Film.acteurs. */
    @ManyToMany(mappedBy = "acteurs")
    private Set<Film> films = new HashSet<>();
}
