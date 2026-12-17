import entity.Order;
import entity.Product;
import org.junit.jupiter.api.Test;
import repository.OrderListRepo;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderListRepoTest {

    @Test
    void getOrders() {
        //GIVEN
        OrderListRepo repo = new OrderListRepo();

        Product product = new Product("1", "Apfel",4.0);
        Order newOrder = new Order("1", List.of(product), Order.Status.COMPLETED);
        repo.addOrder(newOrder);

        //WHEN
        List<Order> actual = repo.getOrders();

        //THEN
        List<Order> expected = new ArrayList<>();
        Product product1 = new Product("1", "Apfel",4.0);
        expected.add(new Order("1", List.of(product1), Order.Status.COMPLETED));

        assertEquals(expected, actual);
    }

    @Test
    void getOrderById() {
        //GIVEN
        OrderListRepo repo = new OrderListRepo();

        Product product = new Product("1", "Apfel",5.0);
        Order newOrder = new Order("1", List.of(product), Order.Status.COMPLETED);
        repo.addOrder(newOrder);

        //WHEN
        Order actual = repo.getOrderById("1");

        //THEN
        Product product1 = new Product("1", "Apfel",5.0);
        Order expected = new Order("1", List.of(product1), Order.Status.COMPLETED);

        assertEquals(expected, actual);
    }

    @Test
    void addOrder() {
        //GIVEN
        OrderListRepo repo = new OrderListRepo();
        Product product = new Product("1", "Apfel",1.0);
        Order newOrder = new Order("1", List.of(product), Order.Status.COMPLETED);

        //WHEN
        Order actual = repo.addOrder(newOrder);

        //THEN
        Product product1 = new Product("1", "Apfel",1.0);
        Order expected = new Order("1", List.of(product1), Order.Status.COMPLETED);
        assertEquals(expected, actual);
        assertEquals(expected, repo.getOrderById("1"));
    }

    @Test
    void removeOrder() {
        //GIVEN
        OrderListRepo repo = new OrderListRepo();
        repo.addOrder(new Order("1", List.of(new Product("1", "Apfel",8.0)),Order.Status.COMPLETED));

        //WHEN
        repo.removeOrder("1");

        //THEN
        assertNull(repo.getOrderById("1"));
    }
}
