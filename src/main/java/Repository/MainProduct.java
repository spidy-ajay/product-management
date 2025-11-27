package Repository;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import Utility.product_utility;
import entity.Product;

public class MainProduct {
    public static void getdata() {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add product");
            System.out.println("2. View all products");
            System.out.println("3. Update quantity by ID");
            System.out.println("4. Delete product by ID");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            Session session = product_utility.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            switch (ch) {

            case 1:   // Add Product
                System.out.print("Name: ");
                String name = sc.next();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                System.out.print("Quantity: ");
                int qty = sc.nextInt();
                System.out.print("Manufacturer: ");
                String manu = sc.next();

                Product p = new Product( name,price,qty,manu);
                session.persist(p);
                tx.commit();
                System.out.println("✔ Product Added!");
                break;

            case 2:  // View All Products
                List<Product> list = session.createQuery("from Product", Product.class).list();
                for (Product pr : list) {
                    System.out.println(pr.getId() + " " + pr.getName() + " " + pr.getPrice() + " " + pr.getQuantity() + " " + pr.getManufacturer());
                }
                tx.commit();
                break;

            case 3:  // Update Quantity
                System.out.print("Enter Product ID: ");
                int idu = sc.nextInt();
                Product up = session.get(Product.class, idu);
                if (up != null) {
                    System.out.print("Enter New Quantity: ");
                    int newq = sc.nextInt();
                    up.setQuantity(newq);
                    session.merge(up);
                    tx.commit();
                    System.out.println("✔ Quantity Updated!");
                } else {
                    System.out.println("❌ Product not found");
                    tx.rollback();
                }
                break;

            case 4:  // Delete Product
                System.out.print("Enter Product ID: ");
                int idd = sc.nextInt();
                Product del = session.get(Product.class, idd);
                if (del != null) {
                    session.remove(del);
                    tx.commit();
                    System.out.println("✔ Product Deleted!");
                } else {
                    System.out.println("❌ Product not found");
                    tx.rollback();
                }
                break;

            case 5:
                System.out.println("Thank You!");
                session.close();
                sc.close();
                product_utility.shutdown(); // close factory if you have this method
                System.exit(0);

            default:
                System.out.println("Invalid Choice!");
            }

            session.close();
        }
    }
}
