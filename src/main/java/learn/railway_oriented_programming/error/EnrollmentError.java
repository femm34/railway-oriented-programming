package learn.railway_oriented_programming.error;

public sealed interface EnrollmentError permits StudentNotFound, CourseNotFound, AlreadyEnrolled, CourseFull {
}
