package imfundo_backend.domain;

import java.util.UUID;

public record Lesson(
        UUID id,
        String title,
        Grade grade,
        Subject subject,
        String topic,
        String description
) {
    public Lesson {
        if (id == null) {
            throw new IllegalArgumentException("Lesson ID is required.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Lesson title is required.");
        }
        if (grade == null) {
            throw new IllegalArgumentException("Lesson grade is required.");
        }
        if (subject == null) {
            throw new IllegalArgumentException("Lesson subject is required.");
        }
        if (topic == null || topic.isBlank()) {
            throw new IllegalArgumentException("Lesson topic is required.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Lesson description is required.");
        }
    }
}
