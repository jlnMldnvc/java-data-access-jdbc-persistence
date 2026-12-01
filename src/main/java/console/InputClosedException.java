package console;

/**
 * Thrown when the console input ends (for example Ctrl+D), so the program can exit quietly.
 */
public class InputClosedException extends RuntimeException {

    public InputClosedException() {
        super("Input stream closed");
    }
}