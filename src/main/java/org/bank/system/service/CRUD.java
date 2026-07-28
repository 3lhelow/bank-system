package org.bank.system.service;

import java.util.Optional;

public interface CRUD<T, ID> {

    T create(T entity);

    Optional<T> findById(ID id);

    boolean update(ID id, T entity);

    boolean deleteById(ID id);

}
