import javax.swing.*;
import java.awt.*;
public class SimpleBurgerShop extends JFrame {
	    // Custom Order class
    static class Order {
        String orderId;
        String customerId;
        String customerName;
        int quantity;
        String status;
        double total;

        public Order(String orderId, String customerId, String customerName, int quantity, String status, double total) {
            this.orderId = orderId;
            this.customerId = customerId;
            this.customerName = customerName;
            this.quantity = quantity;
            this.status = status;
            this.total = total;
        }
    }

    private Order[] orders = new Order[100]; // single array to hold all orders
    private int orderCount = 0;

    private final double BURGER_PRICE = 500.0;
    
    
    
    // UI Components
    private JPanel mainPanel;
    private JButton placeOrderBtn, searchOrderBtn, searchCustomerBtn, viewOrdersBtn, updateOrderBtn, exitBtn;

    public SimpleBurgerShop() {
        setTitle("Burger Shop Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        placeOrderBtn = new JButton("1. Place Order");
        searchOrderBtn = new JButton("2. Search Order");
        searchCustomerBtn = new JButton("3. Search Customer");
        viewOrdersBtn = new JButton("4. View Orders");
        updateOrderBtn = new JButton("5. Update Order");
        exitBtn = new JButton("6. Exit");

        mainPanel.add(placeOrderBtn);
        mainPanel.add(searchOrderBtn);
        mainPanel.add(searchCustomerBtn);
        mainPanel.add(viewOrdersBtn);
        mainPanel.add(updateOrderBtn);
        mainPanel.add(exitBtn);

        /*placeOrderBtn.addActionListener(e -> showPlaceOrderDialog());
        searchOrderBtn.addActionListener(e -> showSearchOrderDialog());
        searchCustomerBtn.addActionListener(e -> showSearchCustomerDialog());
        viewOrdersBtn.addActionListener(e -> showViewOrdersDialog());
        updateOrderBtn.addActionListener(e -> showUpdateOrderDialog());
        exitBtn.addActionListener(e -> System.exit(0));*/

        add(mainPanel);
    }
	

	
	
	
        public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimpleBurgerShop shop = new SimpleBurgerShop();
            shop.setVisible(true);
        });
    }
    
    
    
}
