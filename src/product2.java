public class product2 {
    public static void main(String[] args) {

        System.out.println("ТОВАРЫ");

        product[] productsArray = new product[5];

        productsArray[0] = new product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);

        productsArray[1] = new product("iPhone 15 Pro", "12.09.2023",
                "Apple Inc.", "USA", 4499, true);

        productsArray[2] = new product("Sony PlayStation 5", "12.11.2020",
                "Sony Interactive Entertainment.", "China", 6999, false);

        productsArray[3] = new product("GeForce RTX 5070", "05.03.2025",
                "NVIDIA", "China", 2599, true);

        productsArray[4] = new product("Xiaomi 17t Pro", "28.05.2026",
                "Xiaomi Corp.", "China", 4659, false);

        for (product product : productsArray) {
            product.printInfo();
        }

    }
}