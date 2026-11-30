package learn.railway_oriented_programming.model.dao;

import learn.railway_oriented_programming.model.entities.Course;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

@NullMarked
public interface CourseDao extends JpaRepository<Course, UUID> {
}
