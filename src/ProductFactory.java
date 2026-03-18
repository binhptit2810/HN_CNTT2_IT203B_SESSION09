public class ProductFactory {
    
    public static Product createPhysicalProduct(String id, String name, double price, int weight) {
        return new PhysicalProduct(id, name, price, weight);
    }

    public static Product createDigitalProduct(String id, String name, double price, int size) {
        return new DigitalProduct(id, name, price, size);
    }
}
