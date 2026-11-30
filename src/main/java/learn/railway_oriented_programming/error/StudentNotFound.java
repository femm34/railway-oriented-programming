package learn.railway_oriented_programming.error;

import java.util.UUID;

public record StudentNotFound(UUID studentId) implements EnrollmentError {
}
