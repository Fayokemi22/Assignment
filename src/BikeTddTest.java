import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BikeTddTest {

    BikeTdd bikeTdd;

    @BeforeEach
    public void setUp() {

        bikeTdd = new BikeTdd();
    }

    @Test
    void checkIfBikeIsOn() {

        assertTrue(bikeTdd.isBikeOn());
    }

    @Test
    void testForGearAtOne() {
        int speed = 15;
        bikeTdd.isBikeOn();
        int actual = bikeTdd.setSpeedByGearOne(speed);
        int expected = 16;
        assertEquals(expected, actual);
    }

    @Test
    void testForGearAtTwo() {
        bikeTdd.isBikeOn();
        int speed = 15;
        int actual = bikeTdd.getSpeedForGearTwo(speed);
        int expected = 17;
        assertEquals(expected, actual);
    }

    @Test
    void testForGearAtThree() {
        bikeTdd.isBikeOn();
        int speed = 15;
        int actual = bikeTdd.setSpeedForGearThree(speed);
        int expected = 18;
        assertEquals(expected, actual);
    }

    @Test
    void testForGearAtFour() {
        bikeTdd.isBikeOn();
        int speed = 15;
        int actual = bikeTdd.setSpeedForGearFour(speed);
        int expected = 19;
        assertEquals(expected, actual);
    }

    @Test
    void setDeAcceleratedSpeedAtGearOne() {
        bikeTdd.isBikeOn();
        int speed = 15;
        int actual = bikeTdd.setDeAcceleratedSpeedOne(speed);
        int expected = 14;
        assertEquals(expected, actual);
    }

    @Test
    void setDeAcceleratedSpeedAtGearTwo() {
        bikeTdd.isBikeOn();
        int speed = 15;
        int actual = bikeTdd.setDeAcceleratedSpeedByGearTwo(speed);
        int expected = 13;
        assertEquals(expected, actual);
    }

    @Test
    void setDeAcceleratedSpeedAtGearThree() {
        bikeTdd.isBikeOn();
        int speed = 15;
        int actual = bikeTdd.setDeAcceleratedSpeedByGearThree(speed);
        int expected = 12;
        assertEquals(expected, actual);
    }

    @Test
    void setDeAcceleratedSpeedAtGearFour() {
        bikeTdd.isBikeOn();
        int speed = 15;
        int actual = bikeTdd.setDeAcceleratedSpeedByGearFour(speed);
        int expected = 11;
        assertEquals(expected, actual);
    }

    @Test
    void gearOne() {
        int gear = 20;
        bikeTdd.isBikeOn();
        assertEquals("gear One", bikeTdd.gearOne(gear));

    }

    @Test
    void gearTwo() {
        int gear = 22;
        bikeTdd.isBikeOn();
        assertEquals("gear Two", bikeTdd.gearTwo(gear));
    }

    @Test
    void gearThree() {
        int gear = 31;
        bikeTdd.isBikeOn();
        assertEquals("gear Three", bikeTdd.gearThree(gear));
    }
    @Test
    void gearFour() {
        int gear = 42;
        bikeTdd.isBikeOn();
        assertEquals("gear Four", bikeTdd.gearFour(gear));
    }
}
