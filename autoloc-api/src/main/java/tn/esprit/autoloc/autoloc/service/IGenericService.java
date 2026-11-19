package tn.esprit.autoloc.autoloc.service;

public interface IGenericService<T, K>
        extends IReadService<T, K>, IWriteService<T, K>, IDeleteService<K> {
}