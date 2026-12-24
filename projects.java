import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class projects {
    private static final int PORT = 8080;
    private final OrderService orderService = new OrderService();
    private final Path publicDirectory = findPublicDirectory();

    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? PORT : Integer.parseInt(args[0]);
        new projects().start(port);
    }

    private void start(int port) throws IOException {
        if (!Files.isDirectory(publicDirectory)) {
            throw new IllegalStateException("Could not find food-ordering\\public.");
        }

        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/api/menu", this::handleMenu);
        server.createContext("/api/orders", this::handleOrders);
        server.createContext("/", this::handleStaticFile);
        server.start();
        System.out.println("Food ordering app: http://localhost:" + port);
        System.out.println("Demo server only; orders and payment are not persisted or charged.");
    }

    private void handleMenu(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestURI().getPath().equals("/api/menu")) {
            sendJson(exchange, 404, "{\"error\":\"Not found\"}");
            return;
        }
        if (!exchange.getRequestMethod().equals("GET")) {
            exchange.getResponseHeaders().set("Allow", "GET");
            sendJson(exchange, 405, "{\"error\":\"Use GET for the menu\"}");
            return;
        }
        sendJson(exchange, 200, orderService.menuJson());
    }

    private void handleOrders(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestURI().getPath().equals("/api/orders")) {
            sendJson(exchange, 404, "{\"error\":\"Not found\"}");
            return;
        }
        if (!exchange.getRequestMethod().equals("POST")) {
            exchange.getResponseHeaders().set("Allow", "POST");
            sendJson(exchange, 405, "{\"error\":\"Use POST to place an order\"}");
            return;
        }

        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        try {
            Map<String, String> form = parseForm(body);
            sendJson(exchange, 201, orderService.placeOrder(form.get("items"), form.get("payment")));
        } catch (IllegalArgumentException exception) {
            sendJson(exchange, 400, "{\"error\":\"" + escapeJson(exception.getMessage()) + "\"}");
        }
    }

    private void handleStaticFile(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equals("GET")) {
            exchange.getResponseHeaders().set("Allow", "GET");
            sendJson(exchange, 405, "{\"error\":\"Use GET to load the app\"}");
            return;
        }

        String requestPath = exchange.getRequestURI().getPath();
        String fileName;
        String contentType;
        if (requestPath.equals("/") || requestPath.equals("/index.html")) {
            fileName = "index.html";
            contentType = "text/html; charset=utf-8";
        } else if (requestPath.equals("/styles.css")) {
            fileName = "styles.css";
            contentType = "text/css; charset=utf-8";
        } else if (requestPath.equals("/app.js")) {
            fileName = "app.js";
            contentType = "text/javascript; charset=utf-8";
        } else {
            sendJson(exchange, 404, "{\"error\":\"Not found\"}");
            return;
        }

        Path file = publicDirectory.resolve(fileName);
        if (!Files.isRegularFile(file)) {
            sendJson(exchange, 404, "{\"error\":\"App file not found\"}");
            return;
        }
        byte[] content = Files.readAllBytes(file);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(200, content.length);
        exchange.getResponseBody().write(content);
        exchange.close();
    }

    private static Path findPublicDirectory() {
        Path currentDirectory = Paths.get("").toAbsolutePath().normalize();
        Path localPublic = currentDirectory.resolve("public");
        if (Files.isDirectory(localPublic)) {
            return localPublic;
        }
        return currentDirectory.resolve(Paths.get("food-ordering", "public"));
    }

    private static Map<String, String> parseForm(String body) {
        Map<String, String> values = new HashMap<>();
        for (String part : body.split("&")) {
            String[] pair = part.split("=", 2);
            String key = URLDecoder.decode(pair[0], StandardCharsets.UTF_8);
            String value = pair.length == 2 ? URLDecoder.decode(pair[1], StandardCharsets.UTF_8) : "";
            values.put(key, value);
        }
        return values;
    }

    private static void sendJson(HttpExchange exchange, int status, String json) throws IOException {
        byte[] content = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(status, content.length);
        exchange.getResponseBody().write(content);
        exchange.close();
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r");
    }

    private abstract static class MenuItem {
        private final int id;
        private final String name;
        private final String description;
        private final double price;

        protected MenuItem(int id, String name, String description, double price) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.price = price;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public double getPrice() {
            return price;
        }

        public abstract String getCategory();

        public abstract String getIcon();
    }

    private static final class FoodItem extends MenuItem {
        private final String category;
        private final String icon;

        FoodItem(int id, String name, String description, double price, String category, String icon) {
            super(id, name, description, price);
            this.category = category;
            this.icon = icon;
        }

        @Override
        public String getCategory() {
            return category;
        }

        @Override
        public String getIcon() {
            return icon;
        }
    }

    private interface PaymentMethod {
        String getName();

        String process(double amount);
    }

    private static final class CashOnDelivery implements PaymentMethod {
        @Override
        public String getName() {
            return "Cash on delivery";
        }

        @Override
        public String process(double amount) {
            return "Pay $" + String.format(Locale.US, "%.2f", amount) + " when your order arrives.";
        }
    }

    private static final class DemoCardPayment implements PaymentMethod {
        @Override
        public String getName() {
            return "Demo card";
        }

        @Override
        public String process(double amount) {
            return "Demo payment approved for $" + String.format(Locale.US, "%.2f", amount)
                    + " (no real charge was made).";
        }
    }

    private static final class OrderLine {
        private final MenuItem item;
        private final int quantity;

        OrderLine(MenuItem item, int quantity) {
            this.item = item;
            this.quantity = quantity;
        }

        double getLineTotal() {
            return item.getPrice() * quantity;
        }
    }

    private static final class Order {
        private final int id;
        private final List<OrderLine> lines;
        private final PaymentMethod paymentMethod;

        Order(int id, List<OrderLine> lines, PaymentMethod paymentMethod) {
            this.id = id;
            this.lines = List.copyOf(lines);
            this.paymentMethod = paymentMethod;
        }

        int getId() {
            return id;
        }

        double getTotal() {
            double total = 0;
            for (OrderLine line : lines) {
                total += line.getLineTotal();
            }
            return total;
        }

        PaymentMethod getPaymentMethod() {
            return paymentMethod;
        }
    }

    private static final class OrderService {
        private final List<MenuItem> menu = List.of(
                new FoodItem(1, "Classic burger", "Grilled patty, lettuce and house sauce.", 8.99, "Meals", "🍔"),
                new FoodItem(2, "Garden wrap", "Fresh vegetables with creamy herb dressing.", 7.49, "Vegetarian", "🌯"),
                new FoodItem(3, "Margherita pizza", "Tomato, mozzarella and basil.", 11.50, "Meals", "🍕"),
                new FoodItem(4, "Crispy fries", "Golden fries with a pinch of sea salt.", 3.25, "Sides", "🍟"),
                new FoodItem(5, "Lemonade", "Freshly squeezed and served chilled.", 2.50, "Drinks", "🍋"));
        private final AtomicInteger nextOrderId = new AtomicInteger(1001);

        String menuJson() {
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < menu.size(); i++) {
                MenuItem item = menu.get(i);
                if (i > 0) {
                    json.append(",");
                }
                json.append("{\"id\":").append(item.getId())
                        .append(",\"name\":\"").append(escapeJson(item.getName()))
                        .append("\",\"description\":\"").append(escapeJson(item.getDescription()))
                        .append("\",\"price\":").append(item.getPrice())
                        .append(",\"category\":\"").append(escapeJson(item.getCategory()))
                        .append("\",\"icon\":\"").append(escapeJson(item.getIcon()))
                        .append("\"}");
            }
            return json.append("]").toString();
        }

        String placeOrder(String itemsValue, String paymentValue) {
            if (itemsValue == null || itemsValue.isBlank()) {
                throw new IllegalArgumentException("Add at least one menu item.");
            }

            List<OrderLine> lines = new ArrayList<>();
            Set<Integer> selectedIds = new HashSet<>();
            for (String itemValue : itemsValue.split(",")) {
                String[] parts = itemValue.split(":", -1);
                if (parts.length != 2) {
                    throw new IllegalArgumentException("Order items have an invalid format.");
                }

                int itemId;
                int quantity;
                try {
                    itemId = Integer.parseInt(parts[0]);
                    quantity = Integer.parseInt(parts[1]);
                } catch (NumberFormatException exception) {
                    throw new IllegalArgumentException("Item IDs and quantities must be numbers.");
                }
                if (quantity < 1 || quantity > 20) {
                    throw new IllegalArgumentException("Each item quantity must be between 1 and 20.");
                }
                if (!selectedIds.add(itemId)) {
                    throw new IllegalArgumentException("An item can only appear once in the order.");
                }
                lines.add(new OrderLine(findItem(itemId), quantity));
            }

            PaymentMethod paymentMethod;
            if ("cash".equals(paymentValue)) {
                paymentMethod = new CashOnDelivery();
            } else if ("demo-card".equals(paymentValue)) {
                paymentMethod = new DemoCardPayment();
            } else {
                throw new IllegalArgumentException("Choose a valid payment method.");
            }

            Order order = new Order(nextOrderId.getAndIncrement(), lines, paymentMethod);
            double total = order.getTotal();
            return "{\"orderId\":" + order.getId()
                    + ",\"total\":" + String.format(Locale.US, "%.2f", total)
                    + ",\"payment\":\"" + escapeJson(order.getPaymentMethod().getName())
                    + "\",\"message\":\"" + escapeJson(order.getPaymentMethod().process(total)) + "\"}";
        }

        private MenuItem findItem(int id) {
            for (MenuItem item : menu) {
                if (item.getId() == id) {
                    return item;
                }
            }
            throw new IllegalArgumentException("That menu item does not exist.");
        }
    }
}
