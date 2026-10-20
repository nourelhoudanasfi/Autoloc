package tn.esprit.autoloc.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autoloc.domain.Paiement;
import tn.esprit.autoloc.autoloc.repository.IPaiementRepository;

@Service
public class PaiementServiceImpl extends GenericServiceImpl<Paiement, Long> implements IPaiementService {

    public PaiementServiceImpl(IPaiementRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() {
        return "Paiement";
    }

    @Override
    protected Long getId(Paiement p) {
        return p.getId();
    }

    @Override
    protected void setFields(Paiement source, Paiement target) {
        // inutile : le paiement est en lecture seule
    }

    @Override
    public boolean check(Paiement p, boolean isNew) {
        return p != null;
    }

    @Override
    public boolean hasVehicules(Long id) {
        return false;
    }

    @Override
    public Paiement create(Paiement p) {
        throw new UnsupportedOperationException("Paiement en lecture seule");
    }

    @Override
    public Paiement update(Long id, Paiement p) {
        throw new UnsupportedOperationException("Paiement en lecture seule");
    }

    @Override
    public void deleteById(Long id) {
        throw new UnsupportedOperationException("Paiement en lecture seule");
    }
}