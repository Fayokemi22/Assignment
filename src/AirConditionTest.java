import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

 class AirConditionTest {
     AirCondition airCondition;


     @BeforeEach
     public void setup() {
         airCondition = new AirCondition();

     }

     @Test
     public void testForAirCondition() {
         airCondition.turnOn();
         assertTrue(airCondition.isAcOn());
     }

     @Test
     public void testForAirCondition2() {
         airCondition.turnOn();
        airCondition.turnOff();
         assertTrue(airCondition.isAcOff());
     }

     @Test
     public void testForIncreaseTemperature() {
         airCondition.turnOn();
         assertEquals(13, airCondition.increaseTemperature(12));
     }

     @Test
     public void testForDecreaseTemperature() {
         airCondition.turnOff();
         assertEquals(11, airCondition.decreaseTemperature(12));
     }

     @Test
     public void testForTemperatureBeyond30() {
         airCondition.turnOn();
         assertEquals(30, airCondition.temperatureBeyond30(567));
      }

     @Test
     public void testForTemperatureBelow16() {
         airCondition.turnOn();
         assertEquals(16, airCondition.temperatureBelow16(6));
     }

 }