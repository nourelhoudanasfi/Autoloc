package tn.esprit.autoloc.autoloc.service;

public interface IGenericService<T, ID>
        extends IReadService<T, ID>, IWriteService<T, ID>, IDeleteService<ID> {
}