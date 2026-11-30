package learn.railway_oriented_programming.shared;

public sealed interface Result<T, E> permits Success, Failure {
}
