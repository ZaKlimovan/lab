package kainar.lab.controller;

import kainar.lab.entity.Course;
import kainar.lab.entity.Lesson;
import kainar.lab.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseRepository courseRepository;

    // POST /courses [cite: 64]
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        // Если при создании курса переданы уроки, связываем их
        if (course.getLessons() != null) {
            for (Lesson lesson : course.getLessons()) {
                lesson.setCourse(course);
            }
        }
        return courseRepository.save(course);
    }

    // POST /courses/{courseId}/lessons [cite: 65]
    // 3. Добавление уроков в курс [cite: 53]
    @PostMapping("/{courseId}/lessons")
    public Course addLessonToCourse(@PathVariable Long courseId, @RequestBody Lesson lesson) {
        Course course = courseRepository.findById(courseId).orElseThrow();

        lesson.setCourse(course);
        course.getLessons().add(lesson);

        // Сохранение Course сохранит и Lesson благодаря CascadeType.ALL [cite: 54]
        return courseRepository.save(course);
    }

    // GET /courses/{id} [cite: 66]
    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id) {
        return courseRepository.findById(id).orElseThrow();
    }
}
