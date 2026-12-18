package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "boutique")
public class Boutique extends BaseEntity {

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 20)
    private String telephone;

    @Column(length = 100)
    private String email;

    @Embedded
    private Adresse adresse;

    /** Code ISO 4217 de la monnaie de la boutique (XOF, EUR...). */
    @Column(nullable = false, length = 3)
    private String devise = "XOF";

    @Column(nullable = false)
    private Boolean active = true;

    @OneToMany(mappedBy = "boutique")
    private List<Affectation> affectations = new ArrayList<>();

    @OneToMany(mappedBy = "boutique")
    private List<Exemplaire> exemplaires = new ArrayList<>();
}
