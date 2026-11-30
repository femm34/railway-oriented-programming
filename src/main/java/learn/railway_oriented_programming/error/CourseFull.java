package learn.railway_oriented_programming.error;

import java.util.UUID;

public record CourseFull(UUID courseId, int capacity) implements EnrollmentError {
}
