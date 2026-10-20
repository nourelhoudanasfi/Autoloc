package tn.esprit.autoloc.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autoloc.Utils;
import tn.esprit.autoloc.autoloc.domain.Employe;
import tn.esprit.autoloc.autoloc.repository.IEmployeRepository;

@Service
public class EmployeServiceImpl extends GenericServiceImpl<Employe, Long> implements IEmployeService {

    public EmployeServiceImpl(IEmployeRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() { return "Employe"; }

    @Override
    protected Long getId(Employe e) { return e.getId(); }

    @Override
    protected void setFields(Employe source, Employe target) {
        target.setNom(source.getNom());
        target.setPrenom(source.getPrenom());
        target.setRole(source.getRole());
        target.setAgence(source.getAgence());
    }

    @Override
    public boolean check(Employe e, boolean isNew) {
        return e != null
                && !Utils.isNotEmpty(e.getNom())
                && !Utils.isNotEmpty(e.getPrenom())
                && e.getRole() != null;
    }

    @Override
    public boolean hasVehicules(Long id) { return false; }
}