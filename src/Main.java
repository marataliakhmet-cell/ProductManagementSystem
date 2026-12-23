public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Headphones");
        products[0].setCategory("Audio");
        products[0].setPrice(27000);

        products[1] = new Product("Desk Lamp", "Lighting", 12500);

        products[2] = new Product();
        products[2].setName("Football");
        products[2].setCategory("Sport");
        products[2].setPrice(9000);

        products[3] = new Product("Kettle", "Kitchen", 16500);

        products[4] = new Product("Sneakers", "Shoes", 42000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < 5; i++) {
            System.out.println(products[i]);
        }
    }
}
