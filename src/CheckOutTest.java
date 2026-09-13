import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CheckOutTest {
    CheckOut checkout;
    @BeforeEach
    public void setUp() {
        checkout = new CheckOut("Milk",30.00,2,"Miss Bimpe", 10,2,"Mr Lawrence");
    }
    @Test
    public void testThatCheckOutIsNotNull(){
        assertNotNull(checkout);
    }
    @Test
    public void testThatCustomerPurchase(){
        checkout.setCustomerName("Mr Gabriel");
        checkout.setQuantity(2);
        checkout.setUnit(10);
        checkout.isItem("yes");
        checkout.setProductName("Milk");
        checkout.setQuantity(2);
        checkout.setUnit(10);
        checkout.isItem("no");
        checkout.setProductName("Mr Gabriel");
        checkout.setCashierName("Mr Job");
        checkout.setDiscount(5);
        assertNotNull(checkout);
     }


}