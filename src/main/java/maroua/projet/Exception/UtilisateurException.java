package maroua.projet.Exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public class UtilisateurException extends Exception{

    public static final String CIN_NOT_FOUND = "CIN NON TROUVE";
    public static final String UTILISATEUR_EXISTE = "CLIENT EXISTE DEJA";

    private final String code;
    private final String message;

    public UtilisateurException(Type type, String message) {
        this.code = type.getCode();
        this.message = message;
    }

    @Getter
    @AllArgsConstructor
    public enum Type {

        E001("E001", CIN_NOT_FOUND ),
        E002("E002", UTILISATEUR_EXISTE);

        private final String code;
        private final String message;
    }

}
