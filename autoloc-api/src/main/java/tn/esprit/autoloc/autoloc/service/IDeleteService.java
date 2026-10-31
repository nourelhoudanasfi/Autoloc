package tn.esprit.autoloc.autoloc.service;

public interface IDeleteService<ID> {
    void deleteById(ID id);
    boolean hasVehicules(ID id);
}