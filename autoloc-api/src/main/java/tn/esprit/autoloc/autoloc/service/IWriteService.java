package tn.esprit.autoloc.autoloc.service;

public interface IWriteService<T, ID> {
    boolean check(T entity, boolean isNew);
    T create(T entity);
    T update(ID id, T entity);
}