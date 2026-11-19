package tn.esprit.autoloc.autoloc.service;

public interface IDeleteService<K> {
    void deleteById(K id);
    boolean hasVehicules(K id);
}