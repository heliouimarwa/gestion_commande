package maroua.projet.dto;

import lombok.*;


@RequiredArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ResponseUtilisateur {
    private String nom;
    private String prenom;
    private String cin;
}
