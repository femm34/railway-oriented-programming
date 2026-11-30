package learn.railway_oriented_programming.model.entities;

import jakarta.persistence.*;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private @Nullable UUID id;

    private String name;

    @Column(unique = true)
    private String email;

    protected Student() {
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public @Nullable UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
