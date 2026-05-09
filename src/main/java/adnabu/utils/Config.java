package adnabu.utils;

public class Config {

    // Store Details
    public static final String STORE_URL      = 
        "https://adnabu-store-assignment1.myshopify.com";
    public static final String STORE_PASSWORD = "AdNabuQA";
    public static final String SEARCH_TERM    = "snowboard";

    // Timeout Values (in seconds)
    public static final int IMPLICIT_WAIT     = 10;  // Time to find element
    public static final int EXPLICIT_WAIT     = 15;  // Time for specific condition
    public static final int PAGE_LOAD_TIMEOUT = 30;  // Time for page to load

    // Prevents object creation from outside
    private Config() {}
}