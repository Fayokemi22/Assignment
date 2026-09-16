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
    public void testForProductName(){
        checkout.setProductName("Milk");
        assertEquals("Milk",checkout.getProductName());
    }
    @Test
    public void testForProductPrice(){
        checkout.setProductName("Milk");
        checkout.setProductPrice(30.00);
        assertEquals(30.00, checkout.getProductPrice());

    }
    @Test
    public void testForProductQuantity(){
        checkout.setProductName("Milk");
        checkout.setQuantity(15);
        assertEquals(15,checkout.getQuantity());

    }
@Test
    public void testForCustomerName(){
        checkout.setCustomerName("Mrs Ifeoma");
        assertEquals("Mrs Ifeoma",checkout.getCustomerName());
    }
@Test
    public void testForUnit(){
        checkout.setProductName("Milk");
        checkout.setProductPrice(30.00);
        checkout.setQuantity(15);
        checkout.setUnit(1);
        assertEquals(1,checkout.getUnit());
}
@Test
    public void testForDiscount(){
        checkout.setProductName("Milk");
        checkout.setProductPrice(30.00);
        checkout.setQuantity(15);
        checkout.setDiscount(10);
        assertEquals(10,checkout.getDiscount());
    }
    @Test
    public void testForCashierName(){
        checkout.setCustomerName("Miss Faith");
        assertEquals("Miss Faith",checkout.getCustomerName());
    }
}