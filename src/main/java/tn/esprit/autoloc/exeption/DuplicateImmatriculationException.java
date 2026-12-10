package tn.esprit.autoloc.web.exception;

public class DuplicateImmatriculationException
        extends RuntimeException {

    public DuplicateImmatriculationException(String message) {
        super(message);
    }
}