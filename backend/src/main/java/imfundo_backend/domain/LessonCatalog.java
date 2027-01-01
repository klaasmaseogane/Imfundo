package imfundo_backend.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LessonCatalog {

    private final List<Lesson> lessons = new ArrayList<>();

    public void addLesson(Lesson lesson) {
        if (lesson == null) {
            throw new IllegalArgumentException("Lesson cannot be null.");
        }

        boolean duplicate = lessons.stream()
                .anyMatch(existing -> existing.id().equals(lesson.id()));

        if (duplicate) {
            throw new IllegalArgumentException(
                    "A lesson with this ID already exists."
            );
        }

        lessons.add(lesson);
    }

    public Optional<Lesson> findById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("Lesson ID cannot be null.");
        }

        return lessons.stream()
                .filter(lesson -> lesson.id().equals(id))
                .findFirst();
    }

    public List<Lesson> findByGradeAndSubject(Grade grade, Subject subject) {
        if (grade == null || subject == null) {
            throw new IllegalArgumentException(
                    "Grade and subject are required."
            );
        }

        return lessons.stream()
                .filter(lesson -> lesson.grade() == grade)
                .filter(lesson -> lesson.subject() == subject)
                .toList();
    }

    public List<Lesson> getAllLessons() {
        return List.copyOf(lessons);
    }
}
