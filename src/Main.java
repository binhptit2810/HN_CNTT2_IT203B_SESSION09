import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();
        boolean running = true;

        while (running) {
            System.out.println("\n📝---------------------- QUẢN LÝ SẢN PHẨM----------------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Thoát");
            System.out.println("--------------------------------------------------------------");
            System.out.print("Lựa chọn của bạn: ");
            
            int choice = 0;
            try {
                choice = sc.nextInt();
                sc.nextLine(); // Consume newline
            } catch (Exception e) {
                System.out.println("✗ Vui lòng nhập một số hợp lệ!");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    addNewProduct(sc, db);
                    break;
                case 2:
                    db.displayAllProducts();
                    break;
                case 3:
                    updateProduct(sc, db);
                    break;
                case 4:
                    deleteProduct(sc, db);
                    break;
                case 5:
                    System.out.println("Cảm ơn bạn đã sử dụng hệ thống. Tạm biệt!");
                    running = false;
                    break;
                default:
                    System.out.println("✗ Lựa chọn không hợp lệ, vui lòng chọn lại (1-5)");
            }
        }
        sc.close();
    }

    // Hàm thêm mới sản phẩm
    private static void addNewProduct(Scanner sc, ProductDatabase db) {
        System.out.println("\n--- Thêm Mới Sản Phẩm ---");
        System.out.println("Chọn loại sản phẩm:");
        System.out.println("1. Sản phẩm vật lý (Physical Product)");
        System.out.println("2. Sản phẩm kỹ thuật số (Digital Product)");
        System.out.print("Lựa chọn (1 hoặc 2): ");
        
        int productType = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập ID sản phẩm: ");
        String id = sc.nextLine();
        
        // Kiểm tra ID đã tồn tại
        if (db.findProductById(id) != null) {
            System.out.println("✗ ID sản phẩm này đã tồn tại!");
            return;
        }

        System.out.print("Nhập tên sản phẩm: ");
        String name = sc.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        double price = sc.nextDouble();
        sc.nextLine();

        if (productType == 1) {
            System.out.print("Nhập trọng lượng (kg): ");
            int weight = sc.nextInt();
            sc.nextLine();
            Product product = ProductFactory.createPhysicalProduct(id, name, price, weight);
            db.addProduct(product);
        } else if (productType == 2) {
            System.out.print("Nhập dung lượng (MB): ");
            int size = sc.nextInt();
            sc.nextLine();
            Product product = ProductFactory.createDigitalProduct(id, name, price, size);
            db.addProduct(product);
        } else {
            System.out.println("✗ Loại sản phẩm không hợp lệ!");
        }
    }

    // Hàm cập nhật sản phẩm
    private static void updateProduct(Scanner sc, ProductDatabase db) {
        System.out.println("\n--- Cập Nhật Sản Phẩm ---");
        System.out.print("Nhập ID sản phẩm cần cập nhật: ");
        String id = sc.nextLine();

        Product product = db.findProductById(id);
        if (product == null) {
            System.out.println("✗ Không tìm thấy sản phẩm!");
            return;
        }

        System.out.println("Sản phẩm hiện tại:");
        product.displayInfo();

        System.out.print("Nhập tên mới (hoặc Enter để bỏ qua): ");
        String newName = sc.nextLine();
        if (!newName.isEmpty()) {
            product.setName(newName);
        }

        System.out.print("Nhập giá mới (nhập -1 để bỏ qua): ");
        double newPrice = sc.nextDouble();
        sc.nextLine();
        if (newPrice != -1) {
            product.setPrice(newPrice);
        }

        // Cập nhật thuộc tính riêng nếu là sản phẩm vật lý
        if (product instanceof PhysicalProduct) {
            System.out.print("Nhập trọng lượng mới (kg) (nhập -1 để bỏ qua): ");
            int newWeight = sc.nextInt();
            sc.nextLine();
            if (newWeight != -1) {
                ((PhysicalProduct) product).setWeight(newWeight);
            }
        }
        // Cập nhật thuộc tính riêng nếu là sản phẩm kỹ thuật số
        else if (product instanceof DigitalProduct) {
            System.out.print("Nhập dung lượng mới (MB) (nhập -1 để bỏ qua): ");
            int newSize = sc.nextInt();
            sc.nextLine();
            if (newSize != -1) {
                ((DigitalProduct) product).setSize(newSize);
            }
        }

        System.out.println("✓ Cập nhật sản phẩm thành công!");
    }

    // Hàm xóa sản phẩm
    private static void deleteProduct(Scanner sc, ProductDatabase db) {
        System.out.println("\n--- Xóa Sản Phẩm ---");
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        String id = sc.nextLine();
        db.deleteProduct(id);
    }
}