package therooster.avisutilisateur.exception;

public class TokenNotFoundException extends RuntimeException {
    private final String defaut = "Token not found";

    public TokenNotFoundException(String message) {
        super(message + " Token not found");
    }

    public TokenNotFoundException() {
        super(" Token not found");
    }
}
