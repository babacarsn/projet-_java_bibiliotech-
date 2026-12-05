package config;

public class Constants {
    public static final String HOST = "localhost";
    public static final String USER = "postgres";
    public static final String PASSWORD = "admin@";
    public static final String DATABASE = "biblio_db";
    public static final int PORT = 5432;
    public static final String URL = "jdbc:postgresql://" + HOST + ":" + PORT + "/" + DATABASE;
}
