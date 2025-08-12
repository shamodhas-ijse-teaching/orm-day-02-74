import config.FactoryConfiguration;
import entity.Customer;
import entity.Order;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/12/2025 2:13 PM
 * Project: Relationship
 * --------------------------------------------
 **/

public class Main {
    public static void main(String[] args) {
        Session session = FactoryConfiguration.getInstance().getSession();

        Transaction transaction = session.beginTransaction();

        Customer customer = new Customer();
        customer.setName("John");

        Order order1 = new Order();
        order1.setOrderDate(Date.valueOf(LocalDate.now()));
        order1.setCustomer(customer);

        Order order2 = new Order();
        order2.setOrderDate(Date.valueOf(LocalDate.now()));
        order2.setCustomer(customer);

        List<Order> orders = new ArrayList<>();
        orders.add(order1);
        orders.add(order2);

        customer.setOrders(orders);

        session.persist(customer);
        transaction.commit();

    }
}
