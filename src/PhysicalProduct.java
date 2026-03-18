public class PhysicalProduct extends Product {
    private int weight;

    public PhysicalProduct(String id, String name, double price, int weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Sản Phẩm Vật Lý ===");
        System.out.println("ID: " + id);
        System.out.println("Tên: " + name);
        System.out.println("Giá: " + price);
        System.out.println("Trọng lượng (kg): " + weight);
        System.out.println("====================");
    }
}
