package maroua.projet.repository;

import maroua.projet.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer>{
    Optional<Utilisateur> findByCin(String cin);

    List<Utilisateur> findByIsEnVieTrue();

    @Query("SELECT m FROM Utilisateur m WHERE LOWER(m.nom) LIKE CONCAT('_', 'a', '%')")
    List<Utilisateur> findByDeuxiemeLettreNomEstA();

    List<Utilisateur> findAllByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
}




