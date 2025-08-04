package maroua.projet.mapper;

import maroua.projet.dto.RequestUtilisateur;
import maroua.projet.dto.ResponseUtilisateur;
import maroua.projet.entity.Utilisateur;
import org.springframework.context.annotation.Configuration;

import java.util.Objects;

@Configuration
public class UtilisateurMapper {

    /**
     * Convertit un objet  RequestUtilisateur en entité Utilisateur.
     *
     * @param requestUtilisateur l'objet DTO contenant les données de l'utilisateur à créer ou mettre à jour
     * @return une instance de Utilisateur construite à partir des données fournies dans le DTO
     */
    public Utilisateur requestUtilisateurToUtilisateurEntity(RequestUtilisateur requestUtilisateur) {
        return Utilisateur.builder()
                .nom(requestUtilisateur.getNom())
                .prenom(requestUtilisateur.getPrenom())
                .cin(requestUtilisateur.getCin())
                .dateDeNaissance(requestUtilisateur.getDateDeNaissance())
                .isEnVie(requestUtilisateur.getIsEnVie())
                .build();
    }

    public Utilisateur requestUtilisateurToUtilisateur(RequestUtilisateur requestUtilisateur, Utilisateur user) {
        return Utilisateur.builder()
                .nom(Objects.nonNull(requestUtilisateur.getNom()) ? requestUtilisateur.getNom() : user.getNom())
                .prenom(Objects.nonNull(requestUtilisateur.getPrenom()) ? requestUtilisateur.getPrenom() : user.getPrenom())
                .cin(Objects.nonNull(requestUtilisateur.getCin()) ? requestUtilisateur.getCin() : user.getCin())
                .isEnVie(Objects.nonNull(requestUtilisateur.getIsEnVie()) ? requestUtilisateur.getIsEnVie() : user.getIsEnVie())
                .dateDeNaissance(Objects.nonNull(requestUtilisateur.getDateDeNaissance()) ? requestUtilisateur.getDateDeNaissance() : user.getDateDeNaissance())
                .id(user.getId())
                .build();
    }

    public ResponseUtilisateur utilisateurEntityToResponseUtilisateur(Utilisateur savedUtilisateur) {
        return ResponseUtilisateur.builder()
                .nom(savedUtilisateur.getNom())
                .prenom(savedUtilisateur.getPrenom())
                .cin(savedUtilisateur.getCin())
                .build();
    }

}
