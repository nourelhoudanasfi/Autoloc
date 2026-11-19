package tn.esprit.autoloc.autoloc.service;

import java.util.List;

public interface IReadService<T, K> {
    T findById(K id);
    List<T> findAll();
}