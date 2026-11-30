package learn.railway_oriented_programming.error;

import java.util.UUID;

public record AlreadyEnrolled(UUID studentId, UUID courseId) implements EnrollmentError {
}
