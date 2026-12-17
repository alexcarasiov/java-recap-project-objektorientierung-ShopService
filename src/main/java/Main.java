import entity.Order;
import entity.Product;
import repository.OrderListRepo;
import repository.OrderRepo;
import repository.ProductRepo;
import util.IdService;

void main() {

    ProductRepo productRepo = new ProductRepo();
    OrderRepo orderRepo = new OrderListRepo();
    IdService idService = new IdService();
    ShopService shopService = new ShopService(productRepo, orderRepo, idService);

    List<Product> products = List.of(
            new Product(idService.generateId().toString(), "Chicken", 10.0),
            new Product(idService.generateId().toString(), "Orange", 10.0),
            new Product(idService.generateId().toString(), "Potato",10.0),
            new Product(idService.generateId().toString(), "Cheese",10.0)
    );
    List<String> productIds = new ArrayList<>();
    productIds.add(products.get(0).id());
    productIds.add(products.get(1).id());

    products.forEach(productRepo::addProduct);

    Order order = shopService.addOrder(productIds);
    shopService.updateOrder(order.id(), Order.Status.COMPLETED.getId());


    Path file = Path.of("/Users/oleksiikarasov/projekts/transactions.txt");
    Charset charset = StandardCharsets.US_ASCII;
    try (BufferedReader reader = Files.newBufferedReader(file, charset)) {
        String line = null;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);

        }
    } catch (IOException x) {
        System.err.format("IOException: %s%n", x);
    }


    List<Product> productsList = List.of(
            new Product("1234567", "Apfel", 7.0),
            new Product("2345678", "Orange",8.0)
    );
    List<String> productIdList = productsList.stream().map(Product::id).toList();
    productsList.forEach(productRepo::addProduct);

    Order order1 = shopService.addOrder(productIdList);
    shopService.updateOrder(order1.id(), Order.Status.IN_DELIVERY.getId());

    shopService.printAllOrders();

}
