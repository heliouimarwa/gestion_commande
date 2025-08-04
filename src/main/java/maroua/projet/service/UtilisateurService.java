package maroua.projet.service;

import lombok.RequiredArgsConstructor;

import maroua.projet.Exception.UtilisateurException;
import maroua.projet.Exception.UtilisateurException.Type;
import maroua.projet.dto.RequestUtilisateur;
import maroua.projet.dto.ResponseUtilisateur;
import maroua.projet.entity.Utilisateur;
import maroua.projet.mapper.UtilisateurMapper;
import maroua.projet.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor

public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    public ResponseUtilisateur ajouter(RequestUtilisateur requestUtilisateur) throws UtilisateurException {
        var utilisateur = utilisateurRepository.findByCin(requestUtilisateur.getCin());
        if(utilisateur.isPresent()) {
            throw new UtilisateurException(Type.E002,UtilisateurException.UTILISATEUR_EXISTE);
        }
        var utilisateurToSave = utilisateurMapper.requestUtilisateurToUtilisateurEntity(requestUtilisateur);
        var savedUtilisateur = utilisateurRepository.save(utilisateurToSave);
        return utilisateurMapper.utilisateurEntityToResponseUtilisateur(savedUtilisateur);
    }



    public List<Utilisateur> AfficherUtilisateur () {
         return utilisateurRepository.findAll();
    }

    public List<Utilisateur> AfficherUtilisateurEnVie () {
        return utilisateurRepository.findByIsEnVieTrue();

    }

    public void SupprimerUtilisateur (Integer id){
        utilisateurRepository.deleteById(id);
    }

    public ResponseUtilisateur modifierUtilisateur(RequestUtilisateur requestUtilisateur) throws UtilisateurException {
        var user = findByCin(requestUtilisateur.getCin());
        var userToSave = utilisateurMapper.requestUtilisateurToUtilisateur(requestUtilisateur, user);
        var savedUtilisateur = utilisateurRepository.save(userToSave);
        return utilisateurMapper.utilisateurEntityToResponseUtilisateur(savedUtilisateur);

    }



    public LocalDateTime AfficherDateDeNaissance(RequestUtilisateur requestUtilisateur) throws UtilisateurException {
        return findByCin(requestUtilisateur.getCin()).getDateDeNaissance();
    }

    public List<Utilisateur> getUtilisateursAvecDeuxiemeLettreNomA() {
        return  utilisateurRepository.findByDeuxiemeLettreNomEstA();
/*        public List<ResponseUtilisateur> getUtilisateursAvecDeuxiemeLettreNomA() {
            return utilisateurRepository.findAll().stream()
                    .filter(u -> u.getNom() != null && u.getNom().length() > 1)
                    .filter(u -> Character.toLowerCase(u.getNom().charAt(1)) == 'a')
                    .map(this::utilisateurEntityToResponseUtilisateur)
                    .toList();
        }*/
    }

    public List<ResponseUtilisateur> chercherNomOrPrenom(String fragment) {
        return utilisateurRepository
                .findAllByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(fragment,fragment)
                .stream()
                .map(utilisateurMapper::utilisateurEntityToResponseUtilisateur)
                .toList();
    }


    private Utilisateur findByCin(String cin) throws UtilisateurException {
        return utilisateurRepository.findByCin(cin)
                .orElseThrow(() -> new UtilisateurException(Type.E001,UtilisateurException.CIN_NOT_FOUND ));
    }

}
