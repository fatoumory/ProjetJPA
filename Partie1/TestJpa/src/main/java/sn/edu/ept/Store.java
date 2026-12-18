package sn.edu.ept;

import jakarta.persistence.*;

@Entity
@Table(name = "store", schema = "boutique")
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "store_id", columnDefinition = "tinyint UNSIGNED not null")
    private Short id;

    public Short getId() {
        return id;
    }

    public void setId(Short id) {
        this.id = id;
    }

    //TODO [Reverse Engineering] generate columns from DB
}