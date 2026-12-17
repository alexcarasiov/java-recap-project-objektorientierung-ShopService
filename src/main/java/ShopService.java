import entity.Order;
import entity.Product;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import repository.OrderMapRepo;
import repository.OrderRepo;
import repository.ProductRepo;
import util.IdService;

import java.math.BigDecimal;
import java.util.*;


@RequiredArgsConstructor
public class ShopService {

    @Getter
    private final ProductRepo productRepo;
    private final OrderRepo orderRepo;
    @Getter
    private final OrderRepo orderMap = new OrderMapRepo();
    private final IdService idService;


    public Order addOrderFromFile(String orderId, List<String> productId) {
        return null;
    }

    public Order addOrder(List<String> productIds) {
        if (!productIds.isEmpty()) {
            List<Product> products = new ArrayList<>();
            for (String productId : productIds) {
                Optional<Product> productToOrder = productRepo.getProductById(productId.trim());
                if (productToOrder.isEmpty()) {
                    System.out.println("Product mit der Id: " + productId + " konnte nicht bestellt werden!");
                    continue;
                }
                try {
                    Product modifiedProduct = productToOrder.get()
                            .withAmount(productToOrder.get().amount()
                                    .subtract(new BigDecimal("1")));

                    productRepo.removeProduct(productToOrder.get().id());
                    productRepo.addProduct(modifiedProduct);
                    products.add(modifiedProduct);
                } catch (Exception ex) {
                    System.out.println("Error Message: " + ex.getMessage() + "\n product is not added.");
                }
            }
            if (!products.isEmpty()) {
                Order newOrder = new Order(idService.generateId().toString(), products, Order.Status.PROCESSING);
                return orderRepo.addOrder(newOrder);
            }
        }

        return null;
    }

    public List<Order> findOrdersByStatus(int statusId) {
        return List.copyOf(
                orderRepo.getOrders()
                .stream()
                .filter(order -> order.status().getId() == statusId)
                .toList()
        );
    }

    // Bonus: Ausstehende Bestellungen
    public Map<String, Order> getOldestOrderPerStatus(Order.Status status) {
        Map<String, Order> ordersMap = new LinkedHashMap<>();
        List<Order> orders = findOrdersByStatus(status.getId())
                .stream()
                .sorted(Comparator.comparing(Order::createdAt))
                .toList();

        for (Order order : orders) {
            ordersMap.put(order.id(),order);
        }

        return ordersMap;
    }

    public Order updateOrder(String orderId, int statusId) {
        Optional<Order.Status> statusOptional = Order.Status.findById(statusId);
        if (statusOptional.isEmpty()) {
            System.out.println("Is not updated. Error statusId");
            return null;
        }

        Order order = orderRepo.getOrderById(orderId);
        if (order == null) {
            System.out.println("Is not updated. Error orderId");
            return null;
        }

        Order modifidOrder = order
                .withId(orderId)
                .withProducts(order.products())
                .withStatus(statusOptional.get());

        orderRepo.removeOrder(orderId);
        orderRepo.addOrder(modifidOrder);
        System.out.println("Status for order with Id: " + orderId + " is updated");

        return modifidOrder;
    }

    public void printAllOrders() {
        for (Order order : orderRepo.getOrders()) {
            System.out.println("\n"+order);
        }
    }


}
