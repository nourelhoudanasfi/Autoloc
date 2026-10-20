package tn.esprit.autoloc.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autoloc.Utils;
import tn.esprit.autoloc.autoloc.domain.Client;
import tn.esprit.autoloc.autoloc.repository.IClientRepository;

@Service
public class ClientServiceImpl extends GenericServiceImpl<Client, Long> implements IClientService {

    public ClientServiceImpl(IClientRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() { return "Client"; }

    @Override
    protected Long getId(Client c) { return c.getId(); }

    @Override
    protected void setFields(Client source, Client target) {
        target.setNom(source.getNom());
        target.setPrenom(source.getPrenom());
        target.setEmail(source.getEmail());
        target.setTelephone(source.getTelephone());
        target.setNumPermis(source.getNumPermis());
        target.setDateInscription(source.getDateInscription());
    }

    @Override
    public boolean check(Client c, boolean isNew) {
        return c != null
                && !Utils.isNotEmpty(c.getNom())
                && !Utils.isNotEmpty(c.getPrenom())
                && !Utils.isNotEmpty(c.getEmail())
                && !Utils.isNotEmpty(c.getTelephone())
                && !Utils.isNotEmpty(c.getNumPermis());
    }

    @Override
    public boolean hasVehicules(Long id) { return false; }
}