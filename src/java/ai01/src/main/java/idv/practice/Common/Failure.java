package idv.practice.Common;

public class Failure<T> implements Result<T> {
    private final String message;

    public Failure(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
