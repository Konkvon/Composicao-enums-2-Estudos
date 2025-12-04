package application;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import entities.Order;
import entities.Orderitem;
import entities.Product;
import entities.enums.OrderStatus;
import entities.Client;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Enter client data:");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Birth date (DD/MM/YYYY): ");
        Date birthdate = sdf.parse(sc.nextLine());
        System.out.println();

        System.out.println("Enter order data:");
        System.out.print("Status: ");
        String status = sc.nextLine();
        Order order = new Order( new Date(), OrderStatus.valueOf(status),new Client(name, email, birthdate));
        System.out.println();

        System.out.print("How many items to this order? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++){
            System.out.printf("Enter #%d item data:\n", i + 1);
            System.out.print("Product name: ");
            sc.nextLine();
            String productname = sc.nextLine();
            System.out.print("Product price: ");
            Double price = sc.nextDouble();
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            Orderitem orderitem = new Orderitem(quantity, price, new Product(productname, price));
            order.addItem(orderitem);
            System.out.println();
        }
        System.out.println();
        System.out.println(order);
        sc.close();
    }
}
