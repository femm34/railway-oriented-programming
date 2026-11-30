package learn.railway_oriented_programming.shared;

public record Failure<T, E>(E error) implements Result<T, E> {
}
