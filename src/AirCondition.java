public class AirCondition {

     private int temperature;

    private boolean isOn;


    public void turnOn() {

        isOn = true;
     }

    public void turnOff() {

        isOn = false;
      }

      public boolean isAcOn() {
        return isOn;

      }

      public boolean isAcOff() {

        return !isOn;
      }

    public int increaseTemperature(int increase) {
        turnOn();
        if (isOn) {
            return increase+1;
        }
    return  0;
    }

    public int decreaseTemperature(int decrease) {
        turnOn();
        if (isOn) {
            return decrease - 1;
        }
        return 0;
    }

    public int temperatureBeyond30(int increase) {
        if (increase >30) {
            temperature = 30;
     }
        return  temperature;
    }
    public int temperatureBelow16(int decrease) {
        if (decrease <16) {
            temperature = 16;
        }
        return  temperature;
    }
}





