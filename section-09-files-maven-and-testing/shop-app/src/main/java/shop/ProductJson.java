package shop;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ProductJson {
    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String json = gson.toJson(new Product("Lamp", 1200));
        System.out.println(json);

        Product product = gson.fromJson(
                "{\"name\":\"Chair\",\"price\":3400}",
                Product.class
        );
        System.out.println(product.name());
    }
}
