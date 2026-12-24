public class Main {
    public static void main(String[] args){
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Smartphone");
        products[0].setCategory("Electronics");
        products[0].setPrice(200000);

        products[1] = new Product("Ball", "Sport", 10000);

        products[2] = new Product();
        products[2].setName("Laptop");
        products[2].setCategory("Electronics");
        products[2].setPrice(450000);

        products[3] = new Product("Rubics Cube", "Games", 10000);
        products[4] = new Product("Keyboard", "Electronics", 15000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++){
            System.out.println(products[i]);
        }
    }
}
