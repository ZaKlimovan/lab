package kainar.lab.controller;

import kainar.lab.entity.Course;
import kainar.lab.entity.Student;
import kainar.lab.repository.CourseRepository;
import kainar.lab.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    // POST /students [cite: 60]
    // 1. Сохранение Student (автоматически сохраняет StudentProfile благодаря CascadeType.ALL) [cite: 48, 49]
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        if (student.getProfile() != null) {
            student.getProfile().setStudent(student); // Поддерживаем двунаправленную связь [cite: 52]
        }
        return studentRepository.save(student);
    }

    // POST /students/{studentId}/courses/{courseId} [cite: 61]
    // 2. Добавление студента на курс (назначаем курс студенту) [cite: 50, 51]
    @PostMapping("/{studentId}/courses/{courseId}")
    public Student assignCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        student.getCourses().add(course);
        return studentRepository.save(student);
    }

    // GET /students/{id} [cite: 62]
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentRepository.findById(id).orElseThrow();
    }

    // 4. Удаление студента (добавил для полноты логики) [cite: 55]
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        // Профиль удалится автоматически, данные курсов останутся [cite: 56, 57]
        studentRepository.deleteById(id);
    }
}
