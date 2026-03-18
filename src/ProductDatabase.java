import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products;
    private Scanner sc;

    // Private constructor để implement Singleton pattern
    private ProductDatabase() {
        this.products = new ArrayList<>();
        this.sc = new Scanner(System.in);
    }

    // Get singleton instance
    public static ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }

    // Thêm sản phẩm
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("✓ Sản phẩm đã được thêm thành công!");
    }

    // Cập nhật sản phẩm theo ID
    public boolean updateProduct(String id, Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.set(i, updatedProduct);
                System.out.println("✓ Cập nhật sản phẩm thành công!");
                return true;
            }
        }
        System.out.println("✗ Không tìm thấy sản phẩm với ID: " + id);
        return false;
    }

    // Xóa sản phẩm theo ID
    public boolean deleteProduct(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.remove(i);
                System.out.println("✓ Xóa sản phẩm thành công!");
                return true;
            }
        }
        System.out.println("✗ Không tìm thấy sản phẩm với ID: " + id);
        return false;
    }

    // Lấy danh sách sản phẩm
    public List<Product> getProducts() {
        return products;
    }

    // Hiển thị danh sách sản phẩm
    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống!");
            return;
        }
        System.out.println("\n====== DANH SÁCH SẢN PHẨM ======");
        for (Product product : products) {
            product.displayInfo();
        }
        System.out.println("================================\n");
    }

    // Tìm sản phẩm theo ID
    public Product findProductById(String id) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                return product;
            }
        }
        return null;
    }
}

