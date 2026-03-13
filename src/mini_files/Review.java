package mini_files;

import master_files.Customer;
import master_files.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Review {

    /**
     * Check if a customer has already reviewed the product.
     *
     * @param customerUser the username of the customer
     * @param productID the ID of the product
     * @return whether review exists
     */
    public static boolean reviewExists(String customerUser, String productID) throws IOException {

        File file = new File(FileNames.reviewsFile);
        boolean exists = false;

        if (file.exists()) {
            Scanner scanner = new Scanner(file);
            // go through file
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts[0].equalsIgnoreCase(productID) && parts[2].equalsIgnoreCase(customerUser)) {
                    exists = true;
                    break;
                }
            }
        }

        return exists;
    }

    /**
     * Get the existing review.
     *
     * @param customerUser the customer's username
     * @param productID the product ID
     * @return the existing review
     * @throws IOException if file not found
     */
    public static String getExistingReview(String customerUser, String productID) throws IOException {
        File file = new File(FileNames.reviewsFile);

        if (file.exists()) {
            Scanner scanner = new Scanner(file);
            // go through file
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts[0].equalsIgnoreCase(productID) && parts[2].equalsIgnoreCase(customerUser)) {
                    return line; // TODO: fix format
                }
            }
        }

        return "";
    }

    /**
     * Calculates the average rating for a specific product.
     *
     * @param productToSearch The product ID.
     * @return The average rating for the product.
     * @throws IOException if an I/O Exception occurs.
     * @throws FileNotFoundException if the review file is not found.
     */
    public static double getAverageRating(String productToSearch) throws IOException, FileNotFoundException {

        // initialize variables
        int totalReviews = 0;
        double totalRating = 0.0;
        File reviewsFile = new File(FileNames.reviewsFile);
        Scanner scanner = new Scanner(reviewsFile);

        // go through file
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[0].equalsIgnoreCase(productToSearch.trim())) {
                double rating = Double.parseDouble(parts[3]);
                totalRating += rating;
                totalReviews++;
            }
        }
        scanner.close();

        double averageRating = totalReviews > 0 ? totalRating / totalReviews : 0.0;
        return averageRating;
    }

    /**
     * Gets the number of 5-star ratings for a specific product.
     * @param productID The product ID.
     * @return The count of 5-star ratings.
     * @throws IOException if an I/O Exception occurs.
     * @throws FileNotFoundException if the review file is not found.
     */
    public static int getNumStars(String productID) throws IOException, FileNotFoundException {
        int fiveStarCount = 0;
        File reviewsFile = new File(FileNames.reviewsFile);

        if (reviewsFile.exists()) {
            Scanner scanner = new Scanner(reviewsFile);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length >= 6 && parts[0].equalsIgnoreCase(productID.trim())) {
                    double rating = Double.parseDouble(parts[3]);
                    if (rating == 5.0) {
                        fiveStarCount++;
                    }
                }
            }
            scanner.close();
        }
        return fiveStarCount;
    }

//    /**
//     * Newly coded - get all the reviews for a product.
//     */
//    public static ArrayList<Review> getReviews(String productID) throws IOException, FileNotFoundException {
//        File reviewsFile = new File(FileNames.reviewsFile);
//        Scanner scanner = new Scanner(reviewsFile);
//        ArrayList<Review> reviews = new ArrayList<>();
//        while (scanner.hasNextLine()) {
//            String line = scanner.nextLine();
//            String[] parts = line.split(",");
//            if (line.contains(productID)) {
//
//            }
//        }
//    }

    /**
     * Gets reviews of a specific product.
     *
     * @param productToSearch The product ID to search for.
     * @return A string containing the search results.
     * @throws IOException if an I/O Exception occurs.
     * @throws FileNotFoundException if the review file is not found.
     */
    public static String getReviewsProduct(String productToSearch) throws IOException, FileNotFoundException {
        int totalReviews = 0;
        double totalRating = 0.0;
        StringBuilder output = new StringBuilder();

        File reviewsFile = new File(FileNames.reviewsFile);
        Scanner scanner = new Scanner(reviewsFile);

        output.append("\nSearch Results for Product: ").append(productToSearch).append("\n");
        output.append("\n===============================================\n");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[0].equalsIgnoreCase(productToSearch.trim())) {
                String reviewer = parts[1];
                String username = parts[2];
                double rating = Double.parseDouble(parts[3]);
                String date = parts[4];
                String reviewText = parts[5];
                totalRating += rating;
                totalReviews++;

                output.append("-----------------------------------------------\n");
                output.append("Reviewer: ").append(reviewer).append("\n");
                output.append("Username: ").append(username).append("\n");
                output.append("Rating: ").append(rating).append("\n");
                output.append("Date: ").append(date).append("\n");
                output.append("Review: ").append(reviewText).append("\n");
                output.append("-----------------------------------------------\n");
            }
        }
        scanner.close();

        double averageRating = totalReviews > 0 ? totalRating / totalReviews : 0.0;

        output.append("-----------------------------------------------\n");
        output.append("Number of reviews: ").append(totalReviews).append("\n");
        output.append("Average rating: ").append(averageRating).append("\n");
        output.append("-----------------------------------------------\n");

        return output.toString();
    }


    /**
     * Saves a new review to the Reviews.txt file.
     *
     * @param product The product name.
     * @param name The reviewer's name.
     * @param uName The reviewer's username.
     * @param stars The star rating.
     * @param date The date of the review.
     * @param reviewText The review text.
     * @throws IOException if an I/O Exception occurs.
     */
    public static void saveReview(String product, String name, String uName, double stars, String date, String reviewText)
            throws IOException {
            FileWriter fw = new FileWriter(FileNames.reviewsFile, true);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);
            String reviewData = product + "," + name + "," + uName + "," + stars + "," + date + "," + reviewText;
            pw.println(reviewData);
            pw.close();
            bw.close();
            fw.close();
    }
}
