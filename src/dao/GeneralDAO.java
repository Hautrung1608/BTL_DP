package dao;

import java.util.List;

/**
 * DAO pattern: interface chung cho moi doi tuong truy cap du lieu.
 */
public interface GeneralDAO<T> {
    List<T> get();

    List<T> getByName(String name);

    T findById(Object id);

    boolean add(T entity);

    boolean edit(T entity);

    boolean remove(T entity);
}
