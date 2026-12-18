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
@Table(name = "employe")
@DiscriminatorValue("EMPLOYE")
public class Employe extends Personne {

    @Column(nullable = false, unique = true, length = 50)
    private String login;

    /** Hash BCrypt (60 caractères), jamais le mot de passe en clair. */
    @Column(name = "mot_de_passe", nullable = false, length = 100)
    private String motDePasse;

    @Column(name = "photo_url", length = 255)
    private String photoUrl;

    @Column(nullable = false)
    private Boolean actif = true;

    @OneToMany(mappedBy = "employe")
    private List<Affectation> affectations = new ArrayList<>();
}
