import dao.GeneralDAO;
import entity.Category;
import entity.Product;
import factory.DAOFactory;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    private static final Scanner sc = new Scanner(System.in);
    private static GeneralDAO<Category> categoryDAO;
    private static GeneralDAO<Product> productDAO;

    public static void main(String[] args) {
        DAOFactory factory = new DAOFactory();
        categoryDAO = factory.getDAO(Category.class);
        productDAO = factory.getDAO(Product.class);
        initData();

        while (true) {
            System.out.println("\n================ MENU ================");
            System.out.println("1.Quản lý danh mục");
            System.out.println("2.Quản lý sản phẩm");
            System.out.println("3.Thoát");
            int choice = inputInt("Lựa chọn của bạn: ");
            switch (choice) {
                case 1:
                    categoryMenu();
                    break;
                case 2:
                    productMenu();
                    break;
                case 3:
                    System.out.println("Kết thúc chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 3.");
            }
        }
    }

    // ======================= DỮ LIỆU MẪU =======================
    private static void initData() {
        categoryDAO.add(new Category(1, "Điện thoại", true));
        categoryDAO.add(new Category(2, "Laptop", true));
        categoryDAO.add(new Category(3, "Phụ kiện", false));

        productDAO.add(new Product("P01", "iPhone 15 Pro", 28990000, 1, true));
        productDAO.add(new Product("P02", "Dell XPS 13", 32500000, 2, true));
        productDAO.add(new Product("P03", "Tai nghe AirPods", 4990000, 3, false));
    }

    // ======================= QUẢN LÝ DANH MỤC =======================
    private static void categoryMenu() {
        while (true) {
            System.out.println("\n________________Quản lý danh mục________________");
            System.out.println("1.Hiển thị d/s danh mục sắp xếp theo tên A-Z");
            System.out.println("2.Thêm mới danh mục");
            System.out.println("3.Cập nhật danh mục");
            System.out.println("4.Xóa danh mục");
            System.out.println("5.Quay lại");
            int choice = inputInt("Lựa chọn của bạn: ");
            switch (choice) {
                case 1:
                    showCategories();
                    break;
                case 2:
                    addCategory();
                    break;
                case 3:
                    editCategory();
                    break;
                case 4:
                    removeCategory();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 5.");
            }
        }
    }

    private static void showCategories() {
        List<Category> list = new ArrayList<>(categoryDAO.get());
        Collator collator = Collator.getInstance(Locale.forLanguageTag("vi-VN"));
        list.sort((a, b) -> collator.compare(a.getName(), b.getName()));
        printCategoryTable(list);
    }

    private static void printCategoryTable(List<Category> list) {
        if (list.isEmpty()) {
            System.out.println("Danh sách danh mục trống.");
            return;
        }
        List<String[]> rows = new ArrayList<>();
        for (Category c : list) {
            rows.add(new String[]{
                    String.valueOf(c.getId()), c.getName(), statusText(c.isStatus())});
        }
        printTable(new String[]{"Mã danh mục", "Tên danh mục", "Trạng thái"}, rows);
    }

    private static void addCategory() {
        System.out.println("--- Thêm mới danh mục ---");
        int id;
        while (true) {
            id = inputInt("Nhập mã danh mục: ");
            if (categoryDAO.findById(id) != null) {
                System.out.println("Mã danh mục " + id + " đã tồn tại, vui lòng nhập mã khác.");
            } else {
                break;
            }
        }
        String name = inputString("Nhập tên danh mục: ");
        boolean status = inputStatus();
        if (categoryDAO.add(new Category(id, name, status))) {
            System.out.println("Thêm mới danh mục thành công.");
        } else {
            System.out.println("Thêm mới danh mục không thành công.");
        }
    }

    private static void editCategory() {
        System.out.println("--- Cập nhật danh mục ---");
        int id = inputInt("Nhập mã danh mục cần cập nhật: ");
        Category old = categoryDAO.findById(id);
        if (old == null) {
            System.out.println("Cập nhật không thành công: không tìm thấy danh mục có mã " + id + ".");
            return;
        }
        System.out.println("Thông tin hiện tại:");
        printCategoryTable(Collections.singletonList(old));
        String name = inputString("Nhập tên danh mục mới: ");
        boolean status = inputStatus();
        if (categoryDAO.edit(new Category(id, name, status))) {
            System.out.println("Cập nhật danh mục thành công.");
        } else {
            System.out.println("Cập nhật danh mục không thành công.");
        }
    }

    private static void removeCategory() {
        System.out.println("--- Xóa danh mục ---");
        int id = inputInt("Nhập mã danh mục cần xóa: ");
        Category c = categoryDAO.findById(id);
        if (c == null) {
            System.out.println("Xóa không thành công: không tìm thấy danh mục có mã " + id + ".");
            return;
        }
        for (Product p : productDAO.get()) {
            if (p.getCategoryId() == id) {
                System.out.println("Xóa không thành công: danh mục đang chứa sản phẩm.");
                return;
            }
        }
        if (categoryDAO.remove(c)) {
            System.out.println("Xóa danh mục thành công.");
        } else {
            System.out.println("Xóa danh mục không thành công.");
        }
    }

    // ======================= QUẢN LÝ SẢN PHẨM =======================
    private static void productMenu() {
        while (true) {
            System.out.println("\n________________Quản lý sản phẩm________________");
            System.out.println("1.Hiển thị d/s sản phẩm");
            System.out.println("2.Thêm mới sản phẩm");
            System.out.println("3.Cập nhật thông tin sản phẩm");
            System.out.println("4.Xóa sản phẩm");
            System.out.println("5.Quay lại");
            int choice = inputInt("Lựa chọn của bạn: ");
            switch (choice) {
                case 1:
                    printProductTable(productDAO.get());
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    editProduct();
                    break;
                case 4:
                    removeProduct();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 5.");
            }
        }
    }

    private static void printProductTable(List<Product> list) {
        if (list.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        List<String[]> rows = new ArrayList<>();
        for (Product p : list) {
            Category c = categoryDAO.findById(p.getCategoryId());
            rows.add(new String[]{
                    p.getId(),
                    p.getName(),
                    String.format("%,.0f", p.getPrice()),
                    c != null ? c.getName() : "(không xác định)",
                    statusText(p.isStatus())});
        }
        printTable(new String[]{"Mã SP", "Tên sản phẩm", "Giá", "Danh mục", "Trạng thái"}, rows);
    }

    private static void addProduct() {
        System.out.println("--- Thêm mới sản phẩm ---");
        if (categoryDAO.get().isEmpty()) {
            System.out.println("Thêm mới không thành công: chưa có danh mục nào, hãy thêm danh mục trước.");
            return;
        }
        String id;
        while (true) {
            id = inputString("Nhập mã sản phẩm: ");
            if (productDAO.findById(id) != null) {
                System.out.println("Mã sản phẩm " + id + " đã tồn tại, vui lòng nhập mã khác.");
            } else {
                break;
            }
        }
        String name = inputString("Nhập tên sản phẩm: ");
        double price = inputPrice();
        int categoryId = inputCategoryId();
        boolean status = inputStatus();
        if (productDAO.add(new Product(id, name, price, categoryId, status))) {
            System.out.println("Thêm mới sản phẩm thành công.");
        } else {
            System.out.println("Thêm mới sản phẩm không thành công.");
        }
    }

    private static void editProduct() {
        System.out.println("--- Cập nhật thông tin sản phẩm ---");
        String id = inputString("Nhập mã sản phẩm cần cập nhật: ");
        Product old = productDAO.findById(id);
        if (old == null) {
            System.out.println("Cập nhật không thành công: không tìm thấy sản phẩm có mã " + id + ".");
            return;
        }
        System.out.println("Thông tin hiện tại:");
        printProductTable(Collections.singletonList(old));
        String name = inputString("Nhập tên sản phẩm mới: ");
        double price = inputPrice();
        int categoryId = inputCategoryId();
        boolean status = inputStatus();
        if (productDAO.edit(new Product(old.getId(), name, price, categoryId, status))) {
            System.out.println("Cập nhật sản phẩm thành công.");
        } else {
            System.out.println("Cập nhật sản phẩm không thành công.");
        }
    }

    private static void removeProduct() {
        System.out.println("--- Xóa sản phẩm ---");
        String id = inputString("Nhập mã sản phẩm cần xóa: ");
        Product p = productDAO.findById(id);
        if (p == null) {
            System.out.println("Xóa không thành công: không tìm thấy sản phẩm có mã " + id + ".");
            return;
        }
        if (productDAO.remove(p)) {
            System.out.println("Xóa sản phẩm thành công.");
        } else {
            System.out.println("Xóa sản phẩm không thành công.");
        }
    }

    // ======================= IN BẢNG =======================
    private static void printTable(String[] headers, List<String[]> rows) {
        int[] widths = new int[headers.length];
        for (int i = 0; i < headers.length; i++) {
            widths[i] = headers[i].length();
        }
        for (String[] row : rows) {
            for (int i = 0; i < row.length; i++) {
                widths[i] = Math.max(widths[i], row[i].length());
            }
        }

        StringBuilder border = new StringBuilder("+");
        for (int w : widths) {
            border.append(repeat('-', w + 2)).append('+');
        }

        System.out.println(border);
        printRow(headers, widths);
        System.out.println(border);
        for (String[] row : rows) {
            printRow(row, widths);
        }
        System.out.println(border);
    }

    private static void printRow(String[] cells, int[] widths) {
        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < cells.length; i++) {
            sb.append(' ').append(cells[i])
              .append(repeat(' ', widths[i] - cells[i].length()))
              .append(" |");
        }
        System.out.println(sb);
    }

    private static String repeat(char ch, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(ch);
        }
        return sb.toString();
    }

    private static String statusText(boolean status) {
        return status ? "Hiện" : "Ẩn";
    }

    // ======================= NHẬP LIỆU =======================
    private static String inputString(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("Không được bỏ trống, vui lòng nhập lại.");
        }
    }

    private static int inputInt(String msg) {
        while (true) {
            try {
                return Integer.parseInt(inputString(msg));
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên.");
            }
        }
    }

    private static double inputPrice() {
        while (true) {
            try {
                double price = Double.parseDouble(inputString("Nhập giá sản phẩm (tối thiểu 1000): "));
                if (price >= 1000) {
                    return price;
                }
                System.out.println("Giá sản phẩm tối thiểu là 1000.");
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số.");
            }
        }
    }

    private static boolean inputStatus() {
        while (true) {
            String s = inputString("Nhập trạng thái (1: Hiện, 0: Ẩn): ");
            if (s.equals("1")) {
                return true;
            }
            if (s.equals("0")) {
                return false;
            }
            System.out.println("Trạng thái chỉ được nhập 1 hoặc 0.");
        }
    }

    private static int inputCategoryId() {
        System.out.println("Danh sách danh mục hiện có:");
        printCategoryTable(categoryDAO.get());
        while (true) {
            int id = inputInt("Nhập mã danh mục: ");
            if (categoryDAO.findById(id) != null) {
                return id;
            }
            System.out.println("Mã danh mục " + id + " không tồn tại, vui lòng nhập lại.");
        }
    }
}
