package master_files;

// import statements
import mini_files.FileNames;
import mini_files.Review;

import java.util.*;
import java.io.*;

/**
 * Customer class manages customer details for the crafter's cafe.
 */
public class Customer {

    // String fields
    private final String username;
    private String name;
    private String email;
    private String password;

    // Lists
    private ArrayList<Product> favourites;
    private ArrayList<Product> viewingHistory;
    private ArrayList<Seller> followedSellers;
    private ArrayList<Product> fiveStarred;

    /**
     * Initialize customer given username.
     * @param username the given username
     * @throws IOException file stuff idk
     */
    public Customer(String username) throws IOException {
        this.username = username;


        // declare variables
        String line;
        Scanner inputFile = new Scanner (new File(FileNames.customerFile));

        // go through file
        while (inputFile.hasNextLine()) {
            line = inputFile.nextLine();
            // if line corresponds to username
            if (line.contains(username)) {
                String[] customerInfo = line.split(",");
                name = customerInfo[1];
                password = customerInfo[2];
                email = customerInfo[3];
                break;
            }
        }
        inputFile.close();

        // favourites
        favourites = new ArrayList<>();
        Scanner inputFile2 = new Scanner(new File(FileNames.customerFavourites));

        // find which line corresponds to the username
        while (inputFile2.hasNext()) {

            line = inputFile2.nextLine();

            // username found
            if (line.contains(username)) {

                // update customerFavourites ArrayList, skipping first element (username)
                String[] favouriteProducts = line.split(",");
                for (int i = 1; i < favouriteProducts.length; i++) {
                    favourites.add(new Product(favouriteProducts[i]));
                }

                break;
            }
        }
        inputFile2.close();

        // initialize viewing history list
        viewingHistory = new ArrayList<>();

        // open customerViewingHistory
        Scanner inputFile3 = new Scanner(new File(FileNames.customerViewingHistory));

        // find which line corresponds to the username
        while (inputFile3.hasNext()) {

            line = inputFile3.nextLine();

            // if line corresponds to username
            if (line.contains(username)) {

                // update viewedProducts ArrayList, skipping first element (username)
                String[] viewedProducts = line.split(",");
                for (int i = 1; i < viewedProducts.length; i++) {
                    viewingHistory.add(new Product(viewedProducts[i]));
                }
                break;
            }
        }
        inputFile3.close();

        // initialize followed sellers list
        followedSellers = new ArrayList<>();

        // open customerFollowedSellers
        Scanner inputFile4 = new Scanner(new File(FileNames.customerFollowedSellers));

        // find which line corresponds to the username
        while (inputFile4.hasNext()) {

            line = inputFile4.nextLine();

            // if line corresponds to username
            if (line.contains(username)) {

                // update followedSellers ArrayList, skipping first element (username)
                String[] followed = line.split(",");
                for (int i = 1; i < followed.length; i++) {
                    followedSellers.add(new Seller(followed[i]));
                }

                break;
            }
        }
        inputFile4.close();
    }


    /**
     * Sets the customer's emailb
     * @param mail the new email of the customer
     */
    public void setEmail(String mail) throws IOException {
        this.email = mail;
        String filename = FileNames.customerFile;

        // create file obj, scanner
        File file = new File(filename);
        Scanner inputFile = new Scanner(file);
        ArrayList<String> lines = new ArrayList<>();

        // read file in
        String line = "";
        while (inputFile.hasNext()) {
            line = inputFile.nextLine();
            if (line.contains(username)) {
                line += username + "," + name + "," + password + "," + mail;
            }
            lines.add(line);
        }

        // write back to file
        PrintWriter pw = new PrintWriter(filename);
        for (String s : lines) {
            pw.println(s);
        }

        pw.close();
        inputFile.close();
    }

    /**
     * Sets the customer's password
     * @param pass the new password of the customer
     */
    public void setPassword(String pass) throws IOException {
        this.password = pass;
        String filename = FileNames.customerFile;

        // create file obj, scanner
        File file = new File(filename);
        Scanner inputFile = new Scanner(file);
        ArrayList<String> lines = new ArrayList<>();

        // read file in
        String line = "";
        while (inputFile.hasNext()) {
            line = inputFile.nextLine();
            if (line.contains(username)) {
                line += username + "," + name + "," + pass + "," + email;
            }
            lines.add(line);
        }
        inputFile.close();

        // write back to file
        PrintWriter pw = new PrintWriter(filename);
        for (String s : lines) {
            pw.println(s);
        }

        pw.close();
    }


    /**
     * Add a product to viewingHistory
     * @param product the product to be added
     * @throws IOException if an I/O error occurs when reading to the file
     */
    public void addToViewingHistory(Product product) throws IOException{
        String filename = FileNames.customerViewingHistory;

        // create file obj, scanner
        File file = new File(filename);
        Scanner inputFile = new Scanner(file);
        ArrayList<String> lines = new ArrayList<>();
        boolean customerFound = false;

        // read file in
        String line = "";
        while (inputFile.hasNext()) {
            line = inputFile.nextLine();
            if (line.contains(username)) {
                customerFound = true;
                line += "," + product.getID();
            }
            lines.add(line);
        }

        // if the customers username was not found in file
        if (!customerFound) {
            lines.add(username + "," + product.getID());
        }

        // write back to file
        PrintWriter pw = new PrintWriter(filename);
        for (String s : lines) {
            pw.println(s);
        }
    }

    /**
     * Add a seller to followedSellers
     * @param seller the seller to be followed
     * @throws IOException if an I/O error occurs when reading to the file
     */
    public void addFollowedSeller(Seller seller) throws IOException{
        String filename = FileNames.customerFollowedSellers;

        // create file obj, scanner
        File file = new File(filename);
        Scanner inputFile = new Scanner(file);
        ArrayList<String> lines = new ArrayList<>();
        boolean customerFound = false;

        // read file in
        String line = "";
        while (inputFile.hasNext()) {
            line = inputFile.nextLine();
            if (line.contains(username)) {
                customerFound = true;
                line += "," + seller.getUsername();
            }
            lines.add(line);
        }

        // if the customers username was not found in file
        if (!customerFound) {
            lines.add(username + "," + seller.getUsername());
        }

        // write back to file
        PrintWriter pw = new PrintWriter(filename);
        for (String s : lines) {
            pw.println(s);
        }
    }

    /**
     * Returns a string that represents the customer's legal full name
     * @return the customer's legal full name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns a string that represents the customer's display name (username)
     * @return the customer's username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns a string that represents the customer's private email
     * @return the customer's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns a string that represents the customer's private password
     * @return the customer's account password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns a string that represents the customer's private password
     * @return the customer's account password
     */
    public ArrayList<Seller> getFollowedSellers() {
        return followedSellers;
    }

    /**
     * Returns a product ArrayList that represents the customer's favourite products list
     * @return a list of the customer's favourited products
     */
    public ArrayList<Product> getFavourites() {
        return favourites;
    }

    /**
     * Returns a product ArrayList that represents the customer's recently viewed products list
     * @return a list of the customer's viewed products
     */
    public ArrayList<Product> getViewingHistory() {
        return viewingHistory;
    }

    /**
     * Returns a string that contains the details of the customer (their own private profile)
     * @return the customer's profile
     */
    public String getProfile() {
        return "Username: " + username + "\nName: " + name + "\nEmail: " + email + "\nPassword: " + password;
    }

    /**
     * Returns a string that contains the details of the customer (admin view)
     * @return the customer's profile
     */
    public String getData() {
        return "" + username + "  |  " + name + "  |  " + email + "  |  " + password;
    }


    /**
     * Returns a string representation of the customer
     * @return a string containing the customer's username, name, email and password
     */
    @Override
    public String toString(){
        return "Username: " + username + "\nName: " + name+ "\nEmail: " + email
                + "\nPassword: " + password;
    }

    /**
     * Algorithm for customer recommendations (bubble sort but set matchCount first):
     * go through each product that exists (and each word in the product's name and
     * description), match similarity to customer's five starred products, favourites,
     * and viewing history, then order by best to worst match
     *
     * @return an ArrayList with the top 10 recommended products
     */
    public ArrayList<Product> recommendedProducts() throws IOException {

        // Set match levels
        int matchFiveStars = 3;
        int matchFavourites = 3;
        int matchViewingHistory = 1;
        double minRating = 3.5;

        // Create lists
        Admin ad = new Admin();
        ArrayList <Product> products = new ArrayList<>();
        products = ad.getProducts();
        Integer[] matchCounter = new Integer[products.size()];

        // Go through each product that exists
        for (int i = 0; i<products.size(); i++) {
            Product checkProduct = products.get(i);
            matchCounter[i] = 0;

            // Match to name (go through each word)
            String[] name = products.get(i).getName().split(" ");
            for (int a = 0; a<name.length; a++) {

                // If not filler word
                if (!isFillerWord(name[a])) {
                    // Match similarity to five starred products
                    if (favourites != null) {
                        for (int b = 0; b < favourites.size(); b++) {
                            Product compareProduct = favourites.get(b);
                            if (compareProduct.getName().contains(name[a])) {
                                matchCounter[i] += matchFiveStars;
                            }
                        }
                    }

                    // Match similarity to favourited products
                    if (favourites != null) {
                        for (int b = 0; b < favourites.size(); b++) {
                            Product compareProduct = favourites.get(b);
                            if (compareProduct.getName().contains(name[a])) {
                                matchCounter[i] += matchFavourites;
                            }
                        }
                    }

                    // Match similarity to viewing history
                    if (viewingHistory != null) {
                        for (int b = 0; b < viewingHistory.size(); b++) {
                            Product compareProduct = viewingHistory.get(b);
                            if (compareProduct.getName().contains(name[a]) && Review.getAverageRating(compareProduct.getName()) > minRating) {
                                matchCounter[i] += matchViewingHistory;
                            }
                        }
                    }

                }

            } // end of check similarity to name

            String[] description = products.get(i).getDescription().split(" ");
            for (int a = 0; a<description.length; a++) {

                // If not filler word
                if (!isFillerWord(description[a])) {
                    // Match similarity to five-starred products
                    if (fiveStarred != null) {
                        for (int b = 0; b < fiveStarred.size(); b++) {
                            Product compareProduct = fiveStarred.get(b);
                            if (compareProduct.getName().contains(description[a])) {
                                matchCounter[i] += matchFiveStars;
                            }
                        }
                    }

                    // Match similarity to favourited products
                    if (favourites != null) {
                        for (int b = 0; b < favourites.size(); b++) {
                            Product compareProduct = favourites.get(b);
                            if (compareProduct.getName().contains(description[a])) {
                                matchCounter[i] += matchFavourites;
                            }
                        }
                    }

                    // Match similarity to viewing history
                    if (viewingHistory != null) {
                        for (int b = 0; b < viewingHistory.size(); b++) {
                            Product compareProduct = viewingHistory.get(b);
                            if (compareProduct.getName().contains(description[a])) {
                                matchCounter[i] += matchViewingHistory;
                            }
                        }
                    }

                }

            } // end of check similarity to description
        } // end of get matchCounter loop

        // Now organize from most to least matches (similar to organize by avg rating method under class master_files.Admin)
        for (int i = 0; i < products.size() -1; i++) {
            for (int j = 0; j < products.size() -i-1; j++) {
                if (matchCounter[j] > matchCounter[j+1]) {

                    // Swap
                    Product temp = products.get(j);
                    products.set(j, products.get(j+1));
                    products.set(j+1, temp);
                }
            }
        }

        // Trim to size
        products.subList(10, products.size()).clear();

        return products;
    } // end method recommendedProducts


    /**
     * Checks if given word is classified as a filler word.
     * @param word the word to check
     * @return a boolean that states whether the word is a filler word
     */
    public boolean isFillerWord(String word) {

        // Filler word list
        List<String> wordsList = Arrays.asList("this", "the", "is", "a", "that", "so", "and", "in");

        boolean match = false;

        // Go through list
        for (String w : wordsList) {

            // If word is a filler word
            if (word.equalsIgnoreCase(w)) {
                match = true;
                break;
            }
        }

        // Return result
        return match;
    } // end method isFillerWord

    public static void main(String[] args) throws IOException {
        Customer c = new Customer("asiatic");
        System.out.println(c.getViewingHistory().size());
    }

}
