package mini_files;

import master_files.Product;
import master_files.User;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ShoppingCart {

    private ArrayList<Product> items;
    private String customerName;

    /**
     * Constructs a new ShoppingCart object and initializes the arrayList.
     */
    public ShoppingCart() {
        items = new ArrayList<>();
        customerName = User.userName;
    }

    public ArrayList<Product> getItems() {
        return items;
    }

    /**
     * Adds items to the product arrayList and saves the items to a text file.
     *
     * @param product the product class
     */
    public void addItem(Product product) {
        items.add(product);
        saveItemToCartFile(product);
    }

    /**
     * Removes items from the product arrayList and updates the cart text file.
     *
     * @param product the product class
     */
    public void removeItem(Product product) throws IOException {
        items.remove(product);
        removeItemFromCartFile(product);
    }


    /**
     * Saves the added item along with the customer name to a text file.
     *
     * @param product the product class
     */
    public void saveItemToCartFile(Product product) {
        String filename = FileNames.cartFile;
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(customerName + "," + product.getName() + "\n");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to cart file.");
        }
    }

    /**
     * Removes the item from the cart text file.
     *
     * @param product the product class
     */
    private void removeItemFromCartFile(Product product) throws IOException{
        String filename = FileNames.cartFile;

        // create file obj, scanner
        File file = new File(filename);
        Scanner inputFile = new Scanner(file);
        ArrayList<String> lines = new ArrayList<>();
        boolean customerFound = false;

        // read file in
        String line = "";
        while (inputFile.hasNext()) {
            line = inputFile.nextLine();
            if (line.contains(customerName)) {
                customerFound = true;
                String[] parts = line.split(",");
                // remove one item
                String prodLine = "";
                for (int i = 0; i < parts.length; i++) {
                    if (!parts[i].equals(product.getName())) {
                        prodLine += parts[i] + ",";
                    }
                }
                lines.add(prodLine);
            }
            lines.add(line);
        }

        // if the customers username was not found in file
        // TODO error check gui
        if (!customerFound) {
            lines.add(customerName + "," + product.getID());
        }

        // write back to file
        PrintWriter pw = new PrintWriter(filename);
        for (String s : lines) {
            pw.println(s);
        }
    }

    /**
     * Gets items from the product arrayList
     */
    public ArrayList<Product> getCart() {
        return items;
    }

    /**
     * Clears the cart (arraylist, txt file)
     */
    public void clearCart() throws FileNotFoundException {
        items.clear();

        File file = new File(FileNames.cartFile);
        Scanner inputFile  = new Scanner(System.in);

        ArrayList<String> lines = new ArrayList<>();
        boolean customer = false;

        // read file in
        String line = "";
        while (inputFile.hasNext()) {
            line = inputFile.nextLine();
            // don't include customer name line
            if (!line.contains(customerName)) {
                lines.add(line);
            }
        }

        // write back to file
        PrintWriter pw = new PrintWriter(file);
        for (String s : lines) {
            pw.println(s);
        }
    }

    /**
     * Displays the items in the cart.
     * TODO GUIFY
     * @return a string that is the cart's items
     */
    public String viewCart() {
        StringBuilder output = new StringBuilder();

        // Check if empty
        if (items.isEmpty()) {
            output.append("Your cart is empty.\n");
        } else {

            // Print cart items
            output.append("Your cart contains:\n");
            for (int i = 0; i < items.size(); i++) {
                Product product = items.get(i);
                output.append((i + 1) + ". " + product.getName() + " - $" + product.getPrice() + "\n");
            }
        }

        // Return output
        return output.toString();
    }

}
