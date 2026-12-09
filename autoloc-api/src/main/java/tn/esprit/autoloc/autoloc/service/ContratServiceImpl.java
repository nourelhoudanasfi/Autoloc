package tn.esprit.autoloc.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autoloc.domain.Contrat;
import tn.esprit.autoloc.autoloc.repository.IContratRepository;

import java.util.List;

@Service
public class ContratServiceImpl extends GenericServiceImpl<Contrat, Long> implements IContratService {

    private final IContratRepository contratRepository;

    public ContratServiceImpl(IContratRepository repository) {
        super(repository);
        this.contratRepository = repository;
    }

    @Override
    public List<Contrat> findSignesAnneeEnCours() {
        return contratRepository.chercherSignesAnneeEnCours();
    }

    @Override
    protected String getEntityName() { return "Contrat"; }

    @Override
    protected Long getId(Contrat c) { return c.getId(); }

    @Override
    protected void setFields(Contrat source, Contrat target) {
        target.setDateSignature(source.getDateSignature());
        target.setMontantTotal(source.getMontantTotal());
        target.setValide(source.isValide());
    }

    @Override
    public boolean check(Contrat c, boolean isNew) {
        return c != null
                && c.getDateSignature() != null
                && c.getMontantTotal() != null;
    }

    @Override
    public boolean hasVehicules(Long id) { return false; }
}