package com.wushu.wushu.entity.training;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.relational.core.sql.In;

@Entity
@Table(schema = "training", name = "hall")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Hall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_location", nullable = false)
    private Location location;

    @Column(nullable = false, length = 100)
    private String name;

    private Integer capacity;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Hall hall)) return false;
        return id != null && id.equals(hall.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}