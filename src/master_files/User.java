package master_files;

/**
 * The user that is logged in.
 * Yes, the global variables help.
 */
public class User {

    public static String userType;
    public static String userName;

    public static void setUserType(String userType) {
        User.userType = userType;
    }

    public static void setUserName(String userName) {
        User.userName = userName;
    }
}
