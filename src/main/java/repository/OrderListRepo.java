package repository;

import entity.Order;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class OrderListRepo implements OrderRepo{
    private List<Order> orders = new ArrayList<>();

    public Order getOrderById(String id) {
        for (Order order : orders) {
            if (order.id().equals(id)) {
                return order;
            }
        }
        return null;
    }

    public Order addOrder(Order newOrder) {
        orders.add(newOrder);
        return newOrder;
    }

    public void removeOrder(String id) {
        for (Order order : orders) {
            if (order.id().equals(id)) {
                orders.remove(order);
                return;
            }
        }
    }
}
