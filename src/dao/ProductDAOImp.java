package dao;

import entity.Product;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO + Singleton cho Product.
 */
public class ProductDAOImp implements GeneralDAO<Product> {
    private List<Product> data;
    private static ProductDAOImp instance;

    private ProductDAOImp() {
        data = new ArrayList<>();
    }

    public static ProductDAOImp getInstance() {
        if (instance == null) {
            instance = new ProductDAOImp();
        }
        return instance;
    }

    @Override
    public List<Product> getByName(String name) {
        List<Product> result = new ArrayList<>();
        String key = name.toLowerCase();
        for (Product p : data) {
            if (p.getName().toLowerCase().contains(key)) {
                result.add(p);
            }
        }
        return result;
    }

    @Override
    public List<Product> get() {
        return data;
    }

    @Override
    public Product findById(Object id) {
        if (id == null) {
            return null;
        }
        String key = id.toString();
        for (Product p : data) {
            if (p.getId().equalsIgnoreCase(key)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean add(Product entity) {
        if (entity == null || findById(entity.getId()) != null) {
            return false;
        }
        return data.add(entity);
    }

    @Override
    public boolean edit(Product entity) {
        if (entity == null) {
            return false;
        }
        Product old = findById(entity.getId());
        if (old == null) {
            return false;
        }
        old.setName(entity.getName());
        old.setPrice(entity.getPrice());
        old.setCategoryId(entity.getCategoryId());
        old.setStatus(entity.isStatus());
        return true;
    }

    @Override
    public boolean remove(Product entity) {
        if (entity == null) {
            return false;
        }
        return data.removeIf(p -> p.getId().equalsIgnoreCase(entity.getId()));
    }
}
