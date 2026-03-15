package practice.ex01.ra.com.busines;

import java.util.List;
import java.util.Scanner;
public class Product {
    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;

    public Product() {
    }

    public Product(int productId, String productName, float price, String category, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void inputData(Scanner scanner, List<Product> productList) {

        // xu ly id
        if (productList.isEmpty()) {
            this.productId = 1;
        } else {
            int max = productList.get(0).getProductId();
            for (Product product : productList) {
                if (product.getProductId() > max) {
                    max = product.getProductId();
                }
            }
            this.productId = max + 1;
        }

        this.productName = inputProductName(scanner, productList);
        System.out.println("Nhap vao gia");
        this.price = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhap vao danh muc");
        this.category = scanner.nextLine();
        System.out.println("Nhap vao quantity");
        this.quantity = Integer.parseInt(scanner.nextLine());
    }

    public String inputProductName(Scanner scanner, List<Product> productList) {
        do {
            System.out.println("Nhap vao ten san pham");
            String productName = scanner.nextLine();
            if(productName.length() >= 10 && productName.length() <= 50){
                boolean checkNameIsExist = false;
                for(Product product : productList){
                    if(product.getProductName().equals(productName)){
                        checkNameIsExist = true;
                        break;
                    }
                }
                if(!checkNameIsExist){
                    return productName;
                }
                System.err.println("San pham da ton tai");
            } else {
                System.err.println("Phai tu 10 - 30 ky tu");
            }
        } while (true);
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
