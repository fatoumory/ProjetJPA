package sn.edu.ept.BoutiqueSpring.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "categorie")
public class Categorie extends BaseEntity {

    @Column(nullable = false, unique = true, length = 50)
    private String nom;
}
