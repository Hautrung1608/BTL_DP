package factory;

import dao.CategoryDAOImp;
import dao.GeneralDAO;
import dao.ProductDAOImp;
import entity.Category;
import entity.Product;

/**
 * Factory pattern: tra ve DAO tuong ung voi lop entity truyen vao.
 */
public class DAOFactory {

    @SuppressWarnings("unchecked")
    public <T> GeneralDAO<T> getDAO(Class<T> _class) {
        if (_class == Category.class) {
            return (GeneralDAO<T>) CategoryDAOImp.getInstance();
        }
        if (_class == Product.class) {
            return (GeneralDAO<T>) ProductDAOImp.getInstance();
        }
        throw new IllegalArgumentException("Khong ho tro DAO cho lop: " + _class.getName());
    }
}
