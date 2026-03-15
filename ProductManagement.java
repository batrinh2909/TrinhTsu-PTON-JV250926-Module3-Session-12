package practice.ex01.ra.com.busines;
import practice.ex01.ra.com.busines.ProductBusiness;

import java.util.Scanner;
public class ProductManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("*********************QUẢN LÝ SẢN PHẨM********************");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Danh sách sản phẩm");
            System.out.println("3. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("4. Thoat");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    ProductBusiness.addProduct(sc);
                    break;
                case 2:
                    ProductBusiness.displayProducts();
                    break;
                case 3:
                    ProductBusiness.sortProductByPriceASC();
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.err.println("Sai lua chon");
            }
        } while (true);
    }
}
