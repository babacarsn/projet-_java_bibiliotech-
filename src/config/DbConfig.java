package config;
import java.sql.*;

public class DbConfig {
    private Connection cnx;
    private PreparedStatement pstm;
    private ResultSet rs;
    private int ok;

    private void connect(){
        try{
            Class.forName("org.postgresql.Driver");

            cnx = DriverManager.getConnection(
                    Constants.URL,
                    Constants.USER,
                    Constants.PASSWORD
                    );
            IO.println("Connexion réussie");
        }catch (SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    public void initPrepar(String sql){
        try{
            connect();
            pstm = cnx.prepareStatement(sql);
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet executeSelect(){
        rs = null;
        try{
            rs = pstm.executeQuery();
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return rs;
    }

    public int executeMAJ(){
        try{
            ok = pstm.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return ok;
    }

    public void close(){
        try{
            if(cnx != null) cnx.close();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PreparedStatement getPstm() {
        return pstm;
    }
}
