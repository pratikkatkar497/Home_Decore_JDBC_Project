package com.demo;

import java.util.List;
import java.util.Scanner;

import com.dao.ProductDao;
import com.model.Product;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDao pd = new ProductDao();

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println(" HANDLOOM INVENTORY SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Add Products");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product By ID");
            System.out.println("4. Search Product By Name");
            System.out.println("5. Search Products By Category");
            System.out.println("6. Delete Product");
            System.out.println("7. Update Product");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

            case 1:

                Product newProduct = new Product();

                System.out.print("Enter Product ID: ");
                newProduct.setProductId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter Product Name: ");
                newProduct.setProductName(sc.nextLine());

                System.out.print("Enter Category: ");
                newProduct.setCategory(sc.nextLine());

                System.out.print("Enter Price: ");
                newProduct.setPrice(sc.nextDouble());

                System.out.print("Enter Quantity: ");
                newProduct.setQuantity(sc.nextInt());

                int inserted = pd.insertProduct(newProduct);

                if (inserted > 0)
                    System.out.println("Product Added Successfully!");
                else
                    System.out.println("Failed to Add Product");

                break;
            
            
                case 2:
                    List<Product> allProducts = pd.searchAllProducts();

                    for (Product p : allProducts) {
                        System.out.println(p);
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    Product productById = pd.searchProductId(id);

                    if (productById != null)
                        System.out.println(productById);
                    else
                        System.out.println("Product Not Found");

                    break;

                case 4:
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    Product productByName = pd.searchProductName(name);

                    if (productByName != null)
                        System.out.println(productByName);
                    else
                        System.out.println("Product Not Found");

                    break;

                case 5:
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    List<Product> categoryProducts =
                            pd.searchByCategory(category);

                    if (categoryProducts.isEmpty()) {
                        System.out.println("No Products Found");
                    } else {
                        for (Product p : categoryProducts) {
                            System.out.println(p);
                        }
                    }

                    break;

                case 6:
                    System.out.print("Enter Product ID to Delete: ");
                    int deleteId = sc.nextInt();

                    int deleted =
                            pd.deleteProductById(deleteId);

                    break;

                case 7:

                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    Product p = pd.searchProductId(updateId);

                    if (p != null) {

                        System.out.println("\nCurrent Product:");
                        System.out.println(p);

                        System.out.println("\n----- UPDATE MENU -----");
                        System.out.println("1. Update Product Name");
                        System.out.println("2. Update Category");
                        System.out.println("3. Update Price");
                        System.out.println("4. Update Quantity");
                        System.out.println("5. Update All Details");
                        System.out.print("Enter Choice: ");

                        int upChoice = sc.nextInt();
                        sc.nextLine();

                        switch (upChoice) {

                            case 1:
                                System.out.print("Enter New Name: ");
                                p.setProductName(sc.nextLine());

                                pd.updateProduct(p);
                                System.out.println("Name Updated Successfully");
                                break;

                            case 2:
                                System.out.print("Enter New Category: ");
                                p.setCategory(sc.nextLine());

                                pd.updateProduct(p);
                                System.out.println("Category Updated Successfully");
                                break;

                            case 3:
                                System.out.print("Enter New Price: ");
                                p.setPrice(sc.nextDouble());

                                pd.updateProduct(p);
                                System.out.println("Price Updated Successfully");
                                break;

                            case 4:
                                System.out.print("Enter New Quantity: ");
                                p.setQuantity(sc.nextInt());

                                pd.updateProduct(p);
                                System.out.println("Quantity Updated Successfully");
                                break;

                            case 5:
                                System.out.print("Enter New Name: ");
                                p.setProductName(sc.nextLine());

                                System.out.print("Enter New Category: ");
                                p.setCategory(sc.nextLine());

                                System.out.print("Enter New Price: ");
                                p.setPrice(sc.nextDouble());

                                System.out.print("Enter New Quantity: ");
                                p.setQuantity(sc.nextInt());

                                pd.updateProduct(p);
                                System.out.println("All Details Updated Successfully");
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }

                    } else {
                        System.out.println("Product Not Found");
                    }

                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 8);

        sc.close();
    }
}