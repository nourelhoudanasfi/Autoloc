package tn.esprit.autoloc.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autoloc.Utils;
import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autoloc.repository.IAgenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BasicAgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;

    @Override
    public boolean check(Agence agence, boolean isNew) {
        if (agence == null) return false;
        if (Utils.isNotEmpty(agence.getNom())) return false;
        if (Utils.isNotEmpty(agence.getVille())) return false;
        if (Utils.isNotEmpty(agence.getAdresse())) return false;
        if (Utils.isNotEmpty(agence.getTelephone())) return false;
        return true;
    }

    // Étape 7
    @Override
    public Agence create(Agence agence) {
        if (agence.getId() != null) {
            throw new IllegalArgumentException("L'identifiant doit être vide lors de la création");
        }
        if (!check(agence, true)) {
            throw new IllegalArgumentException("Agence invalide!");
        }
        return agenceRepository.save(agence);
    }

    // Étape 8
    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", String.valueOf(id)));
    }

    @Override
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    // Étape 9
    @Override
    public Agence update(Long id, Agence agence) {
        Agence existante = findById(id);
        if (!check(agence, false)) {
            throw new IllegalArgumentException("Agence invalide");
        }
        existante.setNom(agence.getNom());
        existante.setVille(agence.getVille());
        existante.setAdresse(agence.getAdresse());
        existante.setTelephone(agence.getTelephone());
        return agenceRepository.save(existante);
    }

    // Étape 10 : sans récupérer les données (existsById)
    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", String.valueOf(id));
        }
        agenceRepository.deleteById(id);
    }

    @Override
    public boolean hasVehicules(Long id) {
        return !findById(id).getVehicules().isEmpty();
    }

    // Partie II, étape 12 : non supporté dans l'implémentation basique
    @Override
    public Agence ajouterEmployes(Long id, Agence agence) {
        throw new UnsupportedOperationException("Non supporté");
    }
}