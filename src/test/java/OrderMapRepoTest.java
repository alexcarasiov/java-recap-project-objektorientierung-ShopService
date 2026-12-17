import entity.Order;
import entity.Product;
import org.junit.jupiter.api.Test;
import repository.OrderMapRepo;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderMapRepoTest {

    @Test
    void getOrders() {
        //GIVEN
        OrderMapRepo repo = new OrderMapRepo();

        Product product = new Product("1", "Apfel", 2.0);
        Order newOrder = new Order("1", List.of(product), Order.Status.COMPLETED);
        repo.addOrder(newOrder);

        //WHEN
        List<Order> actual = repo.getOrders();

        //THEN
        List<Order> expected = new ArrayList<>();
        Product product1 = new Product("1", "Apfel", 2.0);
        expected.add(new Order("1", List.of(product1), Order.Status.COMPLETED));

        assertEquals(expected, actual);
    }

    @Test
    void getOrderById() {
        //GIVEN
        OrderMapRepo repo = new OrderMapRepo();

        Product product = new Product("1", "Apfel", 3.0);
        Order newOrder = new Order("1", List.of(product), Order.Status.COMPLETED);
        repo.addOrder(newOrder);

        //WHEN
        Order actual = repo.getOrderById("1");

        //THEN
        Product product1 = new Product("1", "Apfel",3.0);
        Order expected = new Order("1", List.of(product1), Order.Status.COMPLETED);

        assertEquals(expected, actual);
    }

    @Test
    void addOrder() {
        //GIVEN
        OrderMapRepo repo = new OrderMapRepo();
        Product product = new Product("1", "Apfel",5.0);
        Order newOrder = new Order("1", List.of(product), Order.Status.COMPLETED);

        //WHEN
        Order actual = repo.addOrder(newOrder);

        //THEN
        Product product1 = new Product("1", "Apfel",5.0);
        Order expected = new Order("1", List.of(product1), Order.Status.COMPLETED);
        assertEquals(expected, actual);
        assertEquals(expected, repo.getOrderById("1"));
    }

    @Test
    void removeOrder() {
        //GIVEN
        OrderMapRepo repo = new OrderMapRepo();
        repo.addOrder(new Order("1", List.of(new Product("1", "Apfel",6.0)), Order.Status.COMPLETED));

        //WHEN
        repo.removeOrder("1");

        //THEN
        assertNull(repo.getOrderById("1"));
    }
}
