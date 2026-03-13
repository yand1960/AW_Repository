package yand.aw.repository;

import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class RepositoryJdbc implements Repository {

    private String url = "";
    private String user ="";
    private String password = "";

    public RepositoryJdbc(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    @Override
    public List<Product> getProducts(){
        List<Product> result = new ArrayList<>();

        try(Connection cn = DriverManager.getConnection(url, user, password)) {
            String sql = "SELECT ProductID, Name, ProductNumber, ListPrice " +
                        "FROM Production.Product ";
            PreparedStatement statement = cn.prepareStatement(sql);
            try(ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {
                    result.add(new Product(
                            rs.getInt("ProductID"),
                            rs.getString("Name"),
                            rs.getString("ProductNumber"),
                            rs.getDouble("ListPrice")
                    ));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    };


}
