package learn.railway_oriented_programming.shared;

public record Success<T, E>(T value) implements Result<T, E> {
}
