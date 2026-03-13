package master_files;

import mini_files.FileNames;
import mini_files.Review;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Seller {

    // fields
    private final String username;
    private String password, name, email, bioLine;
    private int stars = 0, followers = 0;
    private double avgRating;
    private final int numSpacesSellerItems = 3, numSpaceSellerBio = 6;

    // lists
    private ArrayList<String> items;
    private ArrayList<Product> products;
    // private ArrayList<Donations> donations;

    /**
     * Create a seller object.
     * @param username the username of the seller
     */
    public Seller(String username) throws IOException {
        this.username = username;


        ArrayList<String> bio = new ArrayList<String>();
        int total = 0;

        // instantiate arraylists
        items = new ArrayList<>();
        products = new ArrayList<>();

        // seller and items txt file
        File myfile = new File(FileNames.sellerAndItems);
        Scanner inputFile = new Scanner(myfile);

        // populate arrayList
        while (inputFile.hasNext()) {
            String line = inputFile.nextLine();
            if (line.contains(username)) {
                items.add(line);
            }
            else if (!items.isEmpty()) {
                break;
            }
        }
        inputFile.close();

        String[] textLine;
        // loop through programs and create product objects corresponding to seller
        for (int i = 0; i < items.size(); i++) {
            textLine = items.get(i).split(",");

            // if seller name on product match current seller
            if (textLine[0].equalsIgnoreCase(username)) {
                products.add(new Product(textLine[1]));
            }
        }


        // read from seller info textfile and populate the array
        File myfile2 = new File(FileNames.sellerBio);
        Scanner inputFile2 = new Scanner(myfile2);

        // populate arraylist from textfile
        while (inputFile2.hasNext()) {
            bio.add(inputFile2.nextLine());
        }

        inputFile2.close();

        // loop through array
        for (int i = 0; i < bio.size(); i++) {

            // split each line by commas
            textLine = bio.get(i).split(",");

            // if seller name matches, then set the variables
            if (textLine[0].equalsIgnoreCase(username)) {
                password = textLine[1];
                name = textLine[2];
                email = textLine[3];
                bioLine = textLine[4];
                stars = Integer.parseInt(textLine[5]);
                followers = Integer.parseInt(textLine[6]);
            }
        }

        // finding the total number of 5 star ratings
        for (int i = 0; i < products.size(); i++) {
            // making a review object
            total += Review.getNumStars(products.get(i).getID());
        }

        //Setting number of stars based on the total number
        stars = total/10;

        //Update the textfile
        //Go through the seller bio textfile
        File myfile3 = new File(FileNames.sellerBio);
        Scanner inputFile3 = new Scanner(myfile3);

        ArrayList<String> lines = new ArrayList<String>();

        // populate arraylist from textfile
        while (inputFile3.hasNextLine()) {
            String line = inputFile3.nextLine();
            // split the line by commas
            textLine = line.split(",");
            // if the first data matches the username
            if (textLine[0].equals(username)) {
                lines.add(username + "," + password + "," + name + "," + email + "," + bioLine + "," + stars + "," + followers);
            }
            // if the first data does not match the username
            else {
                // add to the arrayList
                lines.add(line);
            }
        }

        inputFile3.close();

        // using the arrayList, re-write the seller and items file // TODO
        PrintWriter printw = new PrintWriter (FileNames.sellerBio);

        for (int i = 0; i < lines.size(); i++) {
            printw.println(lines.get(i));
        }

        // close file
        printw.close();
    }

    /**
     * Get the seller's business name.
     * @return business name
     */
    public String getUsername() {
        return username;
    }

    /**
     * Get the seller's password
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    public static void main(String[] args) throws IOException {
        Seller seller = new Seller("vasesForAll");
        Seller sell = new Seller("cozyForever");
    }
}
