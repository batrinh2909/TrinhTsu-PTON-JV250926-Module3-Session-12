package practice.ex01.ra.com.busines;
import collection.Student;
import practice.ex01.ra.com.entity.Product;

import java.util.*;
public class ProductBusiness {
    public static List<Product> products = new ArrayList<>();

    public static void  addProduct(Scanner scanner){
        Product product = new Product();
        product.inputData(scanner, products);
        products.add(product);
    }

    public static void displayProducts(){
        for(Product product:products){
            System.out.println(product.toString());
        }
    }

    public static void sortProductByPriceASC(){
        products.stream().sorted(Comparator.comparing(Product::getPrice)).forEach(product -> System.out.println(product.toString()));
    }
    public static void sortProductByPriceDESC(){
        products.stream().sorted(Comparator.comparing(Product::getPrice).reversed()).forEach(product -> System.out.println(product.toString()));
    }
}
