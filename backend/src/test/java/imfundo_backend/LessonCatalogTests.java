package imfundo_backend;

import imfundo_backend.domain.Grade;
import imfundo_backend.domain.Lesson;
import imfundo_backend.domain.LessonCatalog;
import imfundo_backend.domain.Subject;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class LessonCatalogTests {

    @Test
    void shouldAddAndFindLesson() {
        LessonCatalog catalog = new LessonCatalog();
        Lesson lesson = createLesson();

        catalog.addLesson(lesson);

        assertTrue(catalog.findById(lesson.id()).isPresent());
        assertEquals(lesson, catalog.findById(lesson.id()).orElseThrow());
    }

    @Test
    void shouldRejectDuplicateLessonIds() {
        LessonCatalog catalog = new LessonCatalog();
        Lesson lesson = createLesson();

        catalog.addLesson(lesson);

        assertThrows(
                IllegalArgumentException.class,
                () -> catalog.addLesson(lesson)
        );
    }

    @Test
    void shouldFilterLessonsByGradeAndSubject() {
        LessonCatalog catalog = new LessonCatalog();
        Lesson lesson = createLesson();

        catalog.addLesson(lesson);

        assertEquals(
                1,
                catalog.findByGradeAndSubject(
                        Grade.GRADE_8,
                        Subject.MATHEMATICS
                ).size()
        );

        assertTrue(
                catalog.findByGradeAndSubject(
                        Grade.GRADE_9,
                        Subject.MATHEMATICS
                ).isEmpty()
        );
    }

    @Test
    void shouldRejectLessonWithBlankTitle() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Lesson(
                        UUID.randomUUID(),
                        " ",
                        Grade.GRADE_8,
                        Subject.MATHEMATICS,
                        "Algebra",
                        "Introduction to algebra"
                )
        );
    }

    private Lesson createLesson() {
        return new Lesson(
                UUID.randomUUID(),
                "Introduction to Algebra",
                Grade.GRADE_8,
                Subject.MATHEMATICS,
                "Algebra",
                "Learn basic algebraic expressions."
        );
    }
}
