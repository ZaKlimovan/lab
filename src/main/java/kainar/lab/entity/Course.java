package kainar.lab.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private Integer credits;

    @ManyToMany(mappedBy = "courses")
    @JsonIgnore // Избегаем зацикливания JSON
    private List<Student> students = new ArrayList<>();

    // Сохранение Course сохранит все связанные уроки [cite: 54]
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference // Управляем сериализацией, чтобы не было рекурсии
    private List<Lesson> lessons = new ArrayList<>();
}