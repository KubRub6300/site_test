package com.wushu.wushu.entity.training;


import com.wushu.wushu.entity.common.User;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.relational.core.sql.In;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(schema = "training", name = "trainer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "id_user", unique = true, nullable = false)
    private User user;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private LocalDate hireDate;

    private boolean active = true;

    @ManyToMany
    @JoinTable(
            schema = "training",
            name = "trainer_training_type",
            joinColumns = @JoinColumn(name = "id_trainer"),
            inverseJoinColumns = @JoinColumn(name = "id_training_type")
    )
    private Set<TrainingType> trainingTypes = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Trainer trainer)) return false;
        return id != null && id.equals(trainer.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}