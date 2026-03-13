package master_files;

import mini_files.FileNames;
import mini_files.Review;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Product {


    // fields
    private String id, name, seller;
    private double price;
    private int stock, favourites;
    private String description;
    private ArrayList<Integer> reviews;

    /**
     * Create a product object.
     *
     *@param id the product id
     *@throws IOException if an I/O error occurs while reading the product data from the file
     */
    public Product(String id) throws IOException {
        this.id = id;
        this.reviews = new ArrayList<>();

        // create file, scanner
        File file = new File(FileNames.productFile);
        Scanner scanner = new Scanner(file);
        boolean found = false;

        // find product in file
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");

            // Check if the seller and product name match
            if (parts[1].equalsIgnoreCase(id) || line.contains(id)) {
                this.seller = parts[0];
                this.name = parts[2];
                this.price = Double.parseDouble(parts[3]);
                this.stock = Integer.parseInt(parts[4]);
                this.description = parts[5];
                found = true;
                break;
            }
        }
        scanner.close();
        if (!found) {
            throw new FileNotFoundException("master_files.Product not found in the file. " + id);
        }
    }

    /**
     * Method to check if the product is in stock
     *
     * @return true if th4e product is in stock, false other wise
     */
    public boolean inStock() {
        return stock > 0;
    }

    /**
     * Get ID
     *
     * @return the product ID
     */
    public String getID() {
        return id;
    }

    /**
     * Getter method to get the product's name
     *
     * @return the name of the product
     */
    public String getName() {
        return name;
    }

    /**
     * Getter method to get the product's price
     *
     * @return the price of the product
     */
    public double getPrice() {
        return price;
    }

    /**
     * Getter method to get the product's seller
     *
     * @return the seller of the product
     */
    public String getSeller() {
        return seller;
    }

    /**
     * Getter method to get the product's description
     *
     * @return the description of the product
     */
    public String getDescription() {
        return description;
    }

    /**
     * Getter method to get the product's favoruite count
     *
     * @return the faviorite count of the product
     */
    public int getFavourites() {
        return favourites;
    }

    /**
     * Getter method to get the product's stock
     *
     * @return the stock of the product
     */
    public int getStock() {
        return stock;
    }


    // Gets image path of a product
    public String getImagePath() throws IOException {
        File file = new File(FileNames.productsAndImages);
        Scanner scanner = new Scanner(file);
        String path = "";
        final String prefix = "product_images/";

        // Read all lines except the one to be removed
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            if (line.contains(id)) {
                path = prefix + parts[1];
            }
        }
        scanner.close();
        return path;
    }

    /**
     * Getter Method to get list of reviews of product
     *
     * @return the list of rveiews
     */
    public String getReviews() throws IOException {
        return Review.getReviewsProduct(this.id);
    }

    /**
     * Method to add review to the product
     *
     * @param rating to be added
     * @throws IllegalArgumentException if the rating is not between 1 and 5
     */
    public void addReview(int rating) {
        // Ensure the rating is between 1 and 5
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating should be between 1 and 5.");
        }
        reviews.add(rating);
    }

    /**
     * Method to calculate and get the average rating of the product.
     *
     * @return the average rating of the product
     */
    public double getAverageRating() {
        if (reviews.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (int rating : reviews) {
            sum += rating;
        }
        return (double) sum / reviews.size();
    }

    /**
     * Setter method to update the stock of the product.
     *
     * @param stock the new stock value
     * @throws IllegalArgumentException if the stock is negative
     */
    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock can't be negative.");
        }
        this.stock = stock;
        updateProductFile();
    }

    /**
     * Method to increment the favorites count of the product and update the product details in the text file.
     * It increments the favorites count by 1 and then updates the product's information in the text file.
     * This method should be called whenever a user marks a product as a favorite.
     */
    public void addFavourite() {
        this.favourites++;
        updateProductFile();
    }

    /**
     * Helper method to update the product details in the text file.
     * It reads the existing product information from the "Products.txt" file, updates the favorites count,and then writes the updated information back to the file.
     * This method is called internally after a product's favorites count has been incremented.
     */
    private void updateProductFile() {
        try {
            File file = new File(FileNames.productFile);
            List<String> lines = new ArrayList<>();
            Scanner scanner = new Scanner(file);

            // Read all lines and update the relevant product line
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length >= 6 && parts[0].equalsIgnoreCase(seller) && parts[1].equalsIgnoreCase(id)) {
                    lines.add(seller + "," + id + "," + name + "," + price + "," + stock + "," + description + "," + favourites);
                } else {
                    lines.add(line);
                }
            }
            scanner.close();

            // Write the updated lines back to the file
            PrintWriter writer = new PrintWriter(new FileWriter(file));
            for (String line : lines) {
                writer.println(line);
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

//    // Provides a string representation of the product object including the average rating and favourites count
//    public String toString() {
//        return "Name: " + name + "\n" +
//                "Price: " + price + "\n" +
//                "attempt.Seller: " + seller + "\n" +
//                "Stock: " + stock + "\n" +
//                "Average Rating: " + getAverageRating() + "\n" +
//                "Description: " + description + "\n" +
//                "Favourites: " + favourites;
//    }

    /**
     * Method to add a new product to the text file.
     *
     * @param seller the seller of the product
     * @param id the product id
     * @param name the name of the product
     * @param price the price of the product
     * @param stock the stock of the product
     * @param description of the product
     * @throws IOException if an I/O error occurs
     * @throws IllegalArgumentException if the product already exists for the seller
     */
    public static void addProduct(String seller, String id, String name, double price, int stock, String description) throws IOException {
        if (productExists(seller, id)) {
            throw new IllegalArgumentException("master_files.Product with this name already exists for the seller.");
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(FileNames.productFile, true))) {
            writer.println(seller + "," + id + "," + name + "," + price + "," + stock + "," + description + ",0");
        }
    }

    /**
     * Method to remove a product from all relevant text files.
     *
     * @param seller the seller of the product
     * @param id the id of the product
     * @throws IOException if an I/O error occurs
     */
    public static void removeProduct(String seller, String id) throws IOException {
        removeProductFromFile(FileNames.productFile, seller, id);
        removeProductFromFile(FileNames.customerViewingHistory, seller, id);
        removeProductFromFile(FileNames.customerFavourites, seller, id);
        removeProductFromFile(FileNames.sellerAndItems, seller, id);
    }

    /**
     * Helper method to remove a product from a specified file.
     *
     * @param filename from which to remove the product
     * @param seller of the product to be removed
     * @param id the id of the product to be removed
     * @throws IOException if an I/O error occurs while reading or writing the file
     */
    private static void removeProductFromFile(String filename, String seller, String id) throws IOException {
        File file = new File(filename);
        List<String> lines = new ArrayList<>();
        Scanner scanner = new Scanner(file);

        // Read all lines except the one to be removed
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            if (!(parts.length >= 2 && parts[0].equalsIgnoreCase(seller) && parts[1].equalsIgnoreCase(id))) {
                lines.add(line);
            }
        }
        scanner.close();

        // Write the remaining lines back to the file
        PrintWriter writer = new PrintWriter(new FileWriter(file));
        for (String line : lines) {
            writer.println(line);
        }
        writer.close();
    }

    /**
     * Helper method to check if a product already exists in the file.
     *
     * @param seller the seller of the product
     * @param id the id of the product
     * @return true if the product exists for the given seller and name, false otherwise
     * @throws FileNotFoundException if the Products.txt file is not found
     */
    private static boolean productExists(String seller, String id) throws FileNotFoundException {
        File file = new File(FileNames.productFile);
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[0].equalsIgnoreCase(seller) && parts[1].equalsIgnoreCase(id)) {
                scanner.close();
                return true;
            }
        }
        scanner.close();
        return false;
    }

    /**
     * Search algorithm to find products that match the search query.
     * The results are ordered by relevance.
     *
     * @return a list of products that match the search, ordered by relevance
     * @throws IOException if an I/O error occurs
     */
    public ArrayList<Product> getSimilarProducts() throws FileNotFoundException {
        File file = new File(FileNames.productFile);
        ArrayList<Product> similarProducts = new ArrayList<>();
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            if (parts.length >= 6) {
                try {
                    similarProducts.add(new Product(parts[1]));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        scanner.close();
        return similarProducts;
    }
}
