package learn.railway_oriented_programming.model.dao;

import learn.railway_oriented_programming.model.entities.Enrollment;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

@NullMarked
public interface EnrollmentDao extends JpaRepository<Enrollment, UUID> {
    boolean existsByStudentIdAndCourseId(UUID studentId, UUID courseId);

    long countByCourseId(UUID courseId);

    List<Enrollment> findByCourseId(UUID courseId);
}