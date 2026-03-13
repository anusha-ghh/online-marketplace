package mini_files;

/*
 * Checkout Class
 * Description: The Checkout class is a class that oversees the entire checkout process for customers.
 * It gathers their payment and delivery information and gets them to confirm before formarly checking out.
 */

//import statements
import master_files.*;

import java.time.LocalDate;
import java.io.*;
import java.util.*;
import java.util.regex.Pattern;

public class Checkout {

    // declaring arraylists
    private ArrayList<Product> productList;
    private ArrayList<ShoppingCart> orders;

    // initalizing order instance
    private ShoppingCart order;
//
//    /**
//     * Constructs a new Checkout object, which is used throughout the program.
//     *
//     * @throws IOException if an I/O error occurs.
//     */
//    public Checkout() throws IOException {
//        productList = new ArrayList<>();
//        orders = new ArrayList<>();
//        loadProductsFromFile(FileNames.productFile);
//    }
//
//    /**
//     * Adds products to the product list arrayList, which is then used throughout
//     * the program.
//     *
//     * @param product the Product
//     */
//    public void addProduct(Product product) {
//        productList.add(product);
//    } // end addProd
//
//    /**
//     * Sets the current order.
//     *
//     * @param order the order to set
//     */
//    public void setOrder(ShoppingCart order) {
//        this.order = order;
//    } // end setOrder
//
//
//    /**
//     * This method reads data from the Products.txt file and places them into Product
//     * objects.
//     * MODIFIED
//     * @param fileName the name of the file
//     * @throws IOException if an I/O error occurs
//     */
//    private void loadProductsFromFile(String fileName) throws IOException {
//        BufferedReader br = new BufferedReader(new FileReader(fileName));
//        String line;
//        while ((line = br.readLine()) != null) {
//            String[] parts = line.split(",");
//            String name = parts[1];
//            Product product = new Product(name);
//            addProduct(product);
//        }
//        br.close();
//    } // end loadProdFile
//
//
//    /**
//     * Allows the user to add products to their cart.
//     * TODO GUIFY
//     * @int index an int returning the index of the product that the user wishes to
//     *      add to their cart
//     * @ShoppingCart the shopping cart in which the objects are added
//     */
//    public void addToCart(int index, ShoppingCart cart) {
//        if (index > 0 && index <= productList.size()) {
//            Product product = productList.get(index - 1);
//            if (product.getStock() > 0) {
//                cart.addItem(product);
//                product.setStock(product.getStock() - 1);
//                System.out.println(product.getName() + " added to cart.");
//            } else {
//                System.out.println(product.getName() + " is out of stock.");
//            }
//        } else {
//            System.out.println("Invalid product number.");
//        }
//    } // end addToCart
//
//    /**
//     * Allows the user to remove products from their cart.
//     *
//     * @int index an int returning the index of the product that the user wishes to
//     *      remove from their cart
//     * @ShoppingCart the shopping cart in which the objects are removed
//     */
//    public void removeFromCart(int index, ShoppingCart cart) {
//        if (index > 0 && index <= cart.getItems().size()) {
//            Product product = cart.getItems().get(index - 1);
//            cart.removeItem(product);
//            product.setStock(product.getStock() + 1);
//            System.out.println(product.getName() + " removed from cart.");
//        } else {
//            System.out.println("Invalid item number.");
//        }
//    } // end remove
//
//    /**
//     * Allows the user to pay for the items that are in their class. This method
//     * makes up the majority of the program.
//     * TODO FIX GUI
//     * @ShoppingCart the shopping cart in which the objects are added
//     * @User user the information of the user doing the 'shopping'
//     */
//    public void checkout(ShoppingCart cart, User user) throws IOException {
//        // if the user does not have any items in their cart, they cannot checkout.
//        if (cart.getItems().isEmpty()) {
//            System.out.println("Your cart is empty. Please add items to the cart before checking out.");
//            return;
//        }
//
//        // Display cart summary
//        displayCartSummary(cart);
//
//        // Confirm checkout
//        if (!confirmCheckout()) {
//            System.out.println("Checkout cancelled.");
//            return;
//        }
//
//        // Get payment details
//        PaymentMethod paymentMethod = getPaymentDetails();
//
//        // Validate payment details
//        if (!validatePaymentDetails(paymentMethod)) {
//            System.out.println("Invalid payment details. Please try again.");
//            return;
//        }
//
//        // Get delivery address
//        String deliveryAddress = Delivery.getAddress(scanner);
//
//        // Validate delivery address
//        if (!validateAddress(deliveryAddress)) {
//            System.out.println("Invalid address. Please try again.");
//            return;
//        }
//
//        // Determine if premium delivery is requested
//        boolean isPremiumDelivery = Delivery.askForPremiumDelivery(scanner);
//
//        // Calculate delivery cost and date
//        double distance = Delivery.getDistance(deliveryAddress);
//        double deliveryCost = Delivery.calculateCost(distance, isPremiumDelivery);
//        LocalDate deliveryDate = Delivery.generateDeliveryDate();
//
//
//        // Simulate payment processing
//        if (!processPayment(paymentMethod)) {
//            System.out.println("Payment failed. Please try again.");
//            return;
//        }
//
//        // Place order
//        ShoppingCart order = new ShoppingCart(cart, user, deliveryDate, "Processing", paymentMethod, deliveryAddress);
//        orders.add(order);
//        try {
//            saveOrderToFile(order); // Save order details to file
//        } catch (IOException e) {
//            System.out.println("Error saving order to file: " + e.getMessage());
//        }
//        cart.clearCart(); // Clear the cart after checkout
//        System.out.println("Order placed successfully! Your order will be delivered by " + deliveryDate);
//    } // end checkout
//
//    /**
//     * Allows order data to be saved into the 'OrderHistory.txt' data file — this
//     * data is used to gather order data/history for users and serves as a point for
//     * data analysis.
//     *
//     * @Order order the user's order
//     * @throws IOException if an I/O exception occurs
//     */
//    public void saveOrderToFile(ShoppingCart order) throws IOException {
//        try (BufferedWriter bw = new BufferedWriter(new FileWriter("OrderHistory.txt", true))) {
//            bw.write("User: " + order.getUser().getName() + ", ");
//            bw.write("Payment Info: " + order.getPaymentMethod().getCardType() + ", "
//                    + order.getPaymentMethod().getCardHolderName() + ", ");
//            bw.write("Order Date: " + LocalDate.now() + ", ");
//            bw.write("Delivery Date: " + order.getDeliveryDate() + ", ");
//            bw.write("Delivery Address: " + order.getDeliveryAddress() + ", ");
//            bw.write("Items:\n");
//            for (Product product : order.getCart().getItems()) {
//                bw.write(" - " + product.getName() + " ($" + product.getPrice() + "), ");
//            }
//            bw.write("\n---\n\n");
//            System.out.println("Your order has been saved."); // statement
//        } catch (IOException e) {
//            System.out.println("Error writing to file: " + e.getMessage());
//            throw e;
//        }
//    } // end saveOrderToFile
//
//    /**
//     * Gets the user's payment data (and ensures that it is valid) so that they can
//     * finish the checkout process.
//     * TODO GUIFY
//     */
//    public PaymentMethod getPaymentDetails() {
//        Scanner scanner = new Scanner(System.in);
//        String cardType;
//        String cardHolderName;
//        String cardNumber;
//        String securityCode;
//
//        System.out.println("Enter Payment Details:");
//
//        // Validate card type (may add more idk what other cards exist atp)
//        do {
//            System.out.print("Enter card type (Visa, MasterCard, AmericanExpress): ");
//            cardType = scanner.nextLine();
//        } while (!cardType.equalsIgnoreCase("Visa") && !cardType.equalsIgnoreCase("MasterCard")
//                && !cardType.equalsIgnoreCase("AmericanExpress"));
//
//        // Validate card holder name
//        do {
//            System.out.print("Enter card holder name: ");
//            cardHolderName = scanner.nextLine();
//        } while (!Pattern.matches("[a-zA-Z\\s]+", cardHolderName));
//
//        // Validate card number
//        do {
//            System.out.print("Enter your 16-digit card number: ");
//            cardNumber = scanner.nextLine();
//        } while (!Pattern.matches("\\d{16}", cardNumber));
//
//        // Validate security code
//        do {
//            System.out.print("Enter security code: ");
//            securityCode = scanner.nextLine();
//        } while (!Pattern.matches("\\d{3}", securityCode));
//
//        return new PaymentMethod(cardType, cardHolderName, cardNumber, securityCode);
//    } // end paymentDetails
//
//    /**
//     * Validates the user's payment details.
//     *
//     * @PaymentMethod paymentMethod the user's chosen payment method
//     */
//    public boolean validatePaymentDetails(PaymentMethod paymentMethod) throws IOException {
//        return true; // as of now payment details are assumed to be valid 100% of the time (could add
//        // random checks idk really)
//    } // end boolean
//
//    /**
//     * Validates the user's address etails.
//     *
//     * @String address the address
//     */
//    public boolean validateAddress(String address) {
//        // very little verification
//        return address != null && !address.trim().isEmpty() && Pattern.matches("[a-zA-Z0-9\\s,]+", address);
//        // google maps check??
//        // oh add country checks or something idk
//    } // end validatesAddress
//
//    /**
//     * Generates a random delivery date.
//     */
//    public LocalDate generateDeliveryDate() {
//        Random random = new Random();
//        return LocalDate.now().plusDays(random.nextInt(15)); // randomized delivery data (within 15 days) --> may add
//        // more functionality where faster delivery can be paid for TODO GUIFY
//    }
//
//    /**
//     * Displays a summary of the products in a user's cart.
//     * MODIFIED -- console to stringbuilder
//     * @param cart cart the user's cart
//     */
//    public String displayCartSummary(ShoppingCart cart) {
//        StringBuilder stringBuilder = new StringBuilder();
//        stringBuilder.append("\"Cart Summary:\"\n");
//        for (Product product : cart.getItems()) {
//            stringBuilder.append(" - ").append(product.getName()).append(" ($").append(product.getPrice()).append(")").append("\n");
//        }
//        stringBuilder.append("Total: $").append(cart.getItems().stream().mapToDouble(Product::getPrice).sum()).append("\n");
//        return stringBuilder.toString();
//    } // end displayCartSummary
//
//    /**
//     * Lets the user confirm that they want to proceed further with the checkout.
//     *
//     * TODO GUIFY
//     */
//    private boolean confirmCheckout() {
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Do you want to proceed to checkout? Enter 'yes' to confirm.");
//        String response = scanner.nextLine();
//        return response.equalsIgnoreCase("yes");
//    }
//
//    /**
//     * Stimulates the processing procedure to ensure an authentic online shopping
//     * experience.
//     *  TODO GUIFY
//     * @return payment success
//     */
//    private boolean processPayment() {
//        // Simulate payment processing logic
//        System.out.println("Processing payment...");
//        try {
//            Thread.sleep(2000); // Simulate delay
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        return true; // Assume payment is successful
//    }

}