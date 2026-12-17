import entity.Order;
import entity.Product;
import org.junit.jupiter.api.Test;
import repository.OrderListRepo;
import repository.ProductRepo;
import util.IdService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShopServiceTest {

    @Test
    void addOrderTest() {
        //GIVEN
        ShopService shopService = new ShopService(new ProductRepo(), new OrderListRepo(), new IdService());
        List<String> productsIds = List.of("1");

        //WHEN
        Order actual = shopService.addOrder(productsIds);

        //THEN
        Order expected = new Order("-1", List.of(new Product("1", "Apfel",1.0)), Order.Status.COMPLETED);
        assertEquals(expected.products(), actual.products());
        assertNotNull(actual.id());
    }

    @Test
    void addOrderTest_whenInvalidProductId_expectNull() {
        //GIVEN
        ShopService shopService = new ShopService(new ProductRepo(), new OrderListRepo(), new IdService());
        List<String> productsIds = List.of("1", "2");
        shopService.getProductRepo().removeProduct("1");
        //WHEN
        Order actual = shopService.addOrder(productsIds);

        //THEN
        assertNull(actual);
    }
}
