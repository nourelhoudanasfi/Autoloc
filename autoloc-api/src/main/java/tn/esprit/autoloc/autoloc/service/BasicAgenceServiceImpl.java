package tn.esprit.autoloc.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autoloc.Utils;
import tn.esprit.autoloc.autoloc.domain.Agence;
import tn.esprit.autoloc.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autoloc.repository.AgenceNbVehicules;
import tn.esprit.autoloc.autoloc.repository.IAgenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BasicAgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return agence != null
                && !Utils.isNotEmpty(agence.getNom())
                && !Utils.isNotEmpty(agence.getVille())
                && !Utils.isNotEmpty(agence.getAdresse())
                && !Utils.isNotEmpty(agence.getTelephone());
    }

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

    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", String.valueOf(id)));
    }

    @Override
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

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

    @Override
    public Agence ajouterEmployes(Long id, Agence agence) {
        throw new UnsupportedOperationException("Non supporté");
    }

    @Override
    public Agence findByNom(String nom) {
        return Utils.uniqueResult(agenceRepository.findByNom(nom), "Agence", "le nom", nom);
    }

    @Override
    public List<Agence> findByAdresse(String partieAdresse) {
        return agenceRepository.findByAdresseContainingIgnoreCase(partieAdresse);
    }

    @Override
    public List<AgenceNbVehicules> compterVehiculesParAgence() {
        return agenceRepository.compterVehiculesParAgence();
    }
}