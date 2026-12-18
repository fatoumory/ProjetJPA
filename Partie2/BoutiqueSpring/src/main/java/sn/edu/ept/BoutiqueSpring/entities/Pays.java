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
@Table(name = "pays")
public class Pays extends BaseEntity {

    @Column(name = "code_iso", nullable = false, unique = true, length = 2)
    private String codeIso;

    @Column(nullable = false, unique = true, length = 80)
    private String nom;
}
