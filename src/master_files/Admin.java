package master_files;

/*
  The Admin class manages functionalities for pre-assigned system admin. In the case of the Crafter's Cafe, for the owner of the business.
  Coded by: Anusha Ghosh
  Last modified: June 11, 2024.
 */

// Import statements
import java.util.*;
import java.io.*;
import mini_files.*;

import static mini_files.FileNames.*;

public class Admin {

    // Fields
    private final static String username = "adminUser";
    private final static String password = "adminPassword";

    private final ArrayList <Seller> businesses;
    private final ArrayList <Product> products;
    private final ArrayList <Customer> customers;

    /**
     * Constructor that sets the three fields upon creation.
     * @throws IOException if an IO error occurs while reading the file
     */
    public Admin() throws IOException {

        // Declare variables
        String[] line;
        ArrayList<Product> addProducts = new ArrayList<>();
        ArrayList<Seller> addSellers = new ArrayList<>();
        ArrayList <Customer> addCustomers = new ArrayList<>();

        // Open seller file
        File file = new File (FileNames.sellerBio);
        Scanner inputFile = new Scanner(file);

        // Create and fill Sellers arraylist
        while(inputFile.hasNext()) {
            line = inputFile.nextLine().split(",");
            Seller addSeller = new Seller(line[0]);
            addSellers.add(addSeller);
        }

        // Garbage collection
        this.businesses = addSellers;
        addSellers = null;
        file = null;

        // Open product file
        inputFile.close();
        File file2 = new File(FileNames.productFile);
        inputFile = new Scanner(file2);

        // Create and fill Products arraylist
        while(inputFile.hasNext()) {
            line = inputFile.nextLine().split(",");
            Product addProduct = new Product(line[1]);
            addProducts.add(addProduct);
        }

        inputFile.close();

        // Garbage collection
        this.products = addProducts;
        addProducts = null;
        file2 = null;

        // Open File
        inputFile.close();
        File file3 = new File(FileNames.customerFile);
        inputFile = new Scanner(file3);

        // Create and fill Customers arraylist
        while(inputFile.hasNext()) {
            line = inputFile.nextLine().split(",");
            Customer addCust = new Customer(line[0]);
            addCustomers.add(addCust);
        }

        inputFile.close();
        this.customers = addCustomers;

        // Garbage collection
        addCustomers = null;
        line = null;

    } // end Admin


    /**
     * Returns all the businesses in the Crafter's Cafe.
     * @return a Seller ArrayList of sellers that is all the businesses
     */
    public ArrayList <Seller> getBusinesses() {
        return businesses;
    } // end method getBusinesses

    /**
     * Returns all the products in the Crafter's Cafe
     * @return a Product ArrayList of all products in the system
     */
    public ArrayList <Product> getProducts() {
        return products;
    } // end method getProducts

    /**
     * Returns all the customers registered in the Crafter's Cafe
     * @return a Customer ArrayList of all customers in the system
     */
    public ArrayList <Customer> getCustomers() {
        return customers;
    }// end method getCustomers

    /**
     * Bubble sort algorithm: sorts all products by popularity/avg rating and returns as an ArrayList.
     * @param popularity: whether to sort by popularity or not (other one is by average rating)
     * @return a sorted Product ArrayList
     * @throws IOException if an IO error occurs while reading the file
     */
    public ArrayList <Product> sortProductsBubble(boolean popularity) throws IOException {

        // Initialize variables
        ArrayList <Product> sort = new ArrayList<>();
        sort = products;
        int n = sort.size();

        // Large loop
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {

                // Sort by popularity (# of favourites)
                if (popularity) {
                    // Check if one has larger value (more favourites) than the other
                    if (sort.get(j).getFavourites() > sort.get(j+1).getFavourites()) {

                        // Swap places
                        Product temp = sort.get(j);
                        sort.set(j, sort.get(j+1));
                        sort.set(j+1, temp);
                    }
                }

                // Sort by average Rating
                else {

                    // Check if one has larger value (higher rating) than the other
                    if (Review.getAverageRating(sort.get(j).getName()) > Review.getAverageRating(sort.get(j+i).getName())) {

                        // Swap places
                        Product temp = sort.get(j);
                        sort.set(j, sort.get(j+1));
                        sort.set(j+1, temp);
                    }

                }
            }
        }

        // Return sorted ArrayList
        return sort;
    } // end method SortProductsBubble

    /**
     * Returns the admin username.
     * @return a String that is the admin username
     */
    public static String getUsername() {
        return username;
    } // end method getBusinesses

    /**
     * Returns all the businesses in the Crafter's Cafe.
     * @return a Seller ArrayList of sellers that is all the businesses
     */
    public static String getPassword() {
        return password;
    } // end method getBusinesses

    public static void main(String[] args) throws IOException {
        Admin admin = new Admin();
        System.out.println(admin.sortProductsBubble(true).size());
    }

} // end class Admin