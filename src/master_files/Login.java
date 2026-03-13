package master_files;

import mini_files.FileNames;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Login {

    enum LoginType {CUSTOMER, SELLER, ADMIN}

    // fields
    public LoginType userLogin;
    private int numTypes = 3, numCustomerSpecs = 4, numSellerSpecs = 6, numAdminSpecs = 2;
    private String name = " ";

    /**
     * To check if the user exists in the system
     * @param u The username of the user
     * @param p The password of the user
     * @return If the user exists in the system or not
     */
    public boolean doesUserExist(String u, String p) throws IOException {

        boolean exists = false;
        String[] lineCustomers = new String[numCustomerSpecs];
        String[] lineSellers = new String[numSellerSpecs];
        String[] lineAdmins = new String[numAdminSpecs];

        //Read in the customer textfile
        File filec = new File(FileNames.customerFile);
        Scanner inputFilec = new Scanner(filec);

        //See if the username and password match any of lines
        while (inputFilec.hasNext()) {
            //Get the line seperated by its commas
            lineCustomers = inputFilec.nextLine().split(",");
            //Check if first data is the username and third is the password
            if ((lineCustomers[0].equals(u)) && (lineCustomers[2].equals(p))) {
                exists = true;
                //set the enum variable
                userLogin = LoginType.CUSTOMER;
                //Populate the varible for holding customer's username
                name = lineCustomers[0];
            }
        }

        //Close file
        inputFilec.close();

        //Go through seller File
        //Read in the textfile
        File fileS = new File(FileNames.sellerBio);
        Scanner inputFileS = new Scanner(fileS);

        //See if the username and password match any of lines
        while (inputFileS.hasNext()) {
            //Get the line seperated by its commas
            lineSellers = inputFileS.nextLine().split(",");
            //Check if first data is the username and second is the password
            if ((lineSellers[0].equals(u)) && (lineSellers[1].equals(p))) {
                exists = true;
                //set the enum variable
                userLogin = LoginType.SELLER;
                //Populate the varible for holding customer username
                name = lineSellers[0];
            }
        }

        //Close file
        inputFileS.close();

        // MODIFIED - missing Admin file open/close
        File fileA = new File(FileNames.adminFile);
        Scanner inputFileA = new Scanner(fileA);

        // If matches hard-coded admin/username password
        if (Admin.getUsername().equals(u) && Admin.getPassword().equals(p)) {
            exists = true;
            //set the enum variable
            userLogin = LoginType.ADMIN;
            //Populate the variable for holding admin username
            name = lineAdmins[0];
        }

        //Close file
        inputFileA.close();

        return exists;
        //Note: Always run this method even when you are sure the user exists in the system (TAKE OUT LATER)
    } //end doesUserExist

    /**
     * Populate the user type manually when user reuests to create an account
     * @param type The user type
     */
    public void setUserType(String type) {
        //Go through each of the enum type
        for (int i = 0; i < numTypes; i++) {
            //Set the variable if the string matches the enum data name
            if (type.equalsIgnoreCase(LoginType.values()[i].name())) {
                userLogin = LoginType.values()[i];
            }
        }
    } //end setUserType

    /**
     * To get the type of the user
     * @return the type
     */
    public String getUserType() {
        String user = " ";

        //Switch statements
        switch (userLogin) {
            //If user is a customer
            case CUSTOMER:
                user = "customer";
                break;
            //If user is a seller
            case SELLER:
                user = "seller";
                break;
            //If user is an admin
            case ADMIN:
                user = "admin";
                break;
            default:
                System.out.println("That is not a valid login type");
        }

        return user;
    } //end getUserType

    /**
     * To log-in the customer after confirming they exist in the system
     * @return Customer object
     */
    public Customer loginCustomer() throws IOException{
        Customer customer = new Customer(name);
        User.setUserType("customer");
        User.setUserName(name);
        return customer;
    } // end loginCustomer

    /**
     * To log-in the seller after confirming they exist in the system
     * @return Seller object
     */
    public Seller loginSeller() throws IOException{
        Seller seller = new Seller(name);
        User.setUserType("seller");
        User.setUserName(name);
        return seller;
    } // end loginSeller

    /**
     * To log-in the admin after confirming they exist in the system
     * @return Admin object
     */
    public Admin loginAdmin() throws IOException{
        Admin admin = new Admin();
        User.setUserType("admin");
        User.setUserName(name);
        return admin;
    } //end loginAdmin

    /**
     * To check if the user-created password and username can be accepted
     * @param u The username created
     * @param p The password created
     * @return Whether the password and username can be accepted or not
     */
    public boolean validUsernPass(String u, String p) throws IOException{
        boolean valid = false;

        String[] lineCustomers = new String[numCustomerSpecs];
        String[] lineSellers = new String[numSellerSpecs];
        String[] lineAdmins = new String[numAdminSpecs];
        //Switch statements to open the correct files
        switch (userLogin) {
            case CUSTOMER:
                //Read in the textfile
                File filec = new File(FileNames.customerFile);
                Scanner inputFilec = new Scanner(filec);

                //See if the username and password match any of lines
                while (inputFilec.hasNext()) {
                    //Get the line seperated by its commas
                    lineCustomers = inputFilec.nextLine().split(",");
                    //Check if first data is the username and third is the password
                    if (lineCustomers[0].equals(u)) {
                        valid = true;
                    }
                }

                //Close file
                inputFilec.close();
                break;
            case SELLER:
                //Read in the textfile
                File fileS = new File(FileNames.sellerBio);
                Scanner inputFileS = new Scanner(fileS);

                //See if the username and password match any of lines
                while (inputFileS.hasNext()) {
                    //Get the line seperated by its commas
                    lineSellers = inputFileS.nextLine().split(",");
                    //Check if first data is the username and second is the password
                    if (lineSellers[0].equals(u)) {
                        valid = true;
                    }
                }

                //Close file
                inputFileS.close();
                break;
            case ADMIN: //MODIFY THIS
                //Read in the textfile
                File fileA = new File(FileNames.adminFile);
                Scanner inputFileA = new Scanner(fileA);

                //See if the username and password match any of lines
                while (inputFileA.hasNext()) {
                    //Get the line seperated by its commas
                    lineAdmins = inputFileA.nextLine().split(",");
                    //Check if first data is the username and second is the password (change this comment and everything after for admin)
                    if (lineAdmins[0].equals(u)) {
                        valid = true;
                    }
                }

                //Close file
                inputFileA.close();
                break;
            default:
                System.out.println("That is not a valid login type");
        }

        return valid;
    } //end validUsernPass

    /**
     * To sign-up a customer by adding them to the system data-base after confirming their password and username is acceptable
     * @param u The username of the user
     * @param n The name of the user
     * @param p The password of the user
     * @param e The email of the user
     */
    public void signUpCustomer(String u, String n, String p, String e) throws IOException{
        //Check if the enum type matches customer
        if (userLogin.equals(LoginType.CUSTOMER)) {
            //Open file to update it
            FileWriter fwC = new FileWriter ("Customers.txt", true);
            PrintWriter customerFile = new PrintWriter (fwC);

            customerFile.println(u + "," + n + "," + p + "," + e);

            //Close file
            customerFile.close();

            //Open file to update it
            FileWriter f2 = new FileWriter ("CustomerFavourites.txt", true);
            PrintWriter customerFile2 = new PrintWriter (f2);

            customerFile2.println(u);

            //Close file
            customerFile2.close();

            //Open file to update it
            FileWriter f3 = new FileWriter ("CustomerViewingHistory.txt", true);
            PrintWriter customerFile3 = new PrintWriter (f3);

            customerFile3.println(u);

            //Close file
            customerFile3.close();

            //Open file to update it
            FileWriter f4 = new FileWriter ("CustomerFollowedSellers.txt", true);
            PrintWriter customerFile4 = new PrintWriter (f4);

            customerFile4.println(u);

            //Close file
            customerFile4.close();
        }
        else {
            System.out.println("You cannot create a customer account because you did not intially say that you were a customer");
        }

        //Note to main: now ask them to re-login with their new information (TAKE OUT LATER)
    } //end signUpCustomer

    /**
     * To sign-up a seller by adding them to the system data-base after confirming their password and username is acceptable
     * @param u The username of the user
     * @param p The password of the user
     * @param n The name of the user
     * @param e The email of the user
     * @param bio The bio-line of the user
     */
    public void signUpSeller(String u, String p, String n, String e, String bio) throws IOException{
        //Check if the enum type matches customer
        if (userLogin.equals(LoginType.SELLER)) {
            //Open file to update it
            FileWriter fwS = new FileWriter ("SellerBio.txt", true);
            PrintWriter sellerFile = new PrintWriter (fwS);

            sellerFile.println(u + "," + p + "," + n + "," + e + "," + bio + "," + 0);

            //Close file
            sellerFile.close();
        }
        else {
            System.out.println("You cannot create a seller account because you did not intially say that you were a seller");
        }

        //Note to main: now ask them to re-login with their new information (TAKE OUT LATER)
    } //end signUpSeller
} //end class Login

