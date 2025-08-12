import config.FactoryConfiguration;
import entity.Customer;
import entity.Passport;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/12/2025 12:44 PM
 * Project: Relationship
 * --------------------------------------------
 **/

public class Main {
    public static void main(String[] args) {
        Session session = FactoryConfiguration.getInstance().getSession();

        Transaction transaction = session.beginTransaction();

        Customer customer =new Customer();
        customer.setName("John");

        Passport passport = new Passport();
        passport.setPassportNumber("876556789");

        customer.setPassport(passport);

        session.persist(customer);
        transaction.commit();
    }
}
