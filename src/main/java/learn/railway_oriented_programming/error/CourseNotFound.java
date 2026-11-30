package learn.railway_oriented_programming.error;

import java.util.UUID;

public record CourseNotFound(UUID courseId) implements EnrollmentError {
}
