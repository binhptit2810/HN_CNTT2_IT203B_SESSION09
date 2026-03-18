public class DigitalProduct extends Product {
    private int size; // in MB

    public DigitalProduct(String id, String name, double price, int size) {
        super(id, name, price);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override
    public void displayInfo() {
        System.out.println("Sản Phẩm Kỹ Thuật Số");
        System.out.println("ID: " + id);
        System.out.println("Tên: " + name);
        System.out.println("Giá: " + price);
        System.out.println("Dung lượng (MB): " + size);
    }
}

