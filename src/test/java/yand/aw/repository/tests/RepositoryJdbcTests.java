package yand.aw.repository.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import yand.aw.repository.Repository;
import yand.aw.repository.RepositoryJdbc;


public class RepositoryJdbcTests {

    static Repository repository;

    @BeforeAll
    public static void prepare() {
        repository = new RepositoryJdbc(
            "jdbc:sqlserver://yand.dyndns.org:14333;encrypt=false;database=AdventureWorks",
            "northwind",
            "northwind"
        );
    }

    @Test
    public void testGetProducts() {
        var products = repository.getProducts();
        System.out.println(products.get(10).code);
        Assertions.assertEquals("Adjustable Race", products.get(0).name);
        Assertions.assertEquals("CR-7833", products.get(10).code);
        Assertions.assertEquals(504, products.size());
    }
}
