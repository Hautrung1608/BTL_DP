package dao;

import entity.Category;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO + Singleton cho Category.
 */
public class CategoryDAOImp implements GeneralDAO<Category> {
    private List<Category> data;
    private static CategoryDAOImp instance;

    private CategoryDAOImp() {
        data = new ArrayList<>();
    }

    public static CategoryDAOImp getInstance() {
        if (instance == null) {
            instance = new CategoryDAOImp();
        }
        return instance;
    }

    @Override
    public List<Category> getByName(String name) {
        List<Category> result = new ArrayList<>();
        String key = name.toLowerCase();
        for (Category c : data) {
            if (c.getName().toLowerCase().contains(key)) {
                result.add(c);
            }
        }
        return result;
    }

    @Override
    public List<Category> get() {
        return data;
    }

    @Override
    public Category findById(Object id) {
        if (!(id instanceof Integer)) {
            return null;
        }
        int key = (Integer) id;
        for (Category c : data) {
            if (c.getId() == key) {
                return c;
            }
        }
        return null;
    }

    @Override
    public boolean add(Category entity) {
        if (entity == null || findById(entity.getId()) != null) {
            return false;
        }
        return data.add(entity);
    }

    @Override
    public boolean edit(Category entity) {
        if (entity == null) {
            return false;
        }
        Category old = findById(entity.getId());
        if (old == null) {
            return false;
        }
        old.setName(entity.getName());
        old.setStatus(entity.isStatus());
        return true;
    }

    @Override
    public boolean remove(Category entity) {
        if (entity == null) {
            return false;
        }
        return data.removeIf(c -> c.getId() == entity.getId());
    }
}
