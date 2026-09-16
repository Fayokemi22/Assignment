 public class BikeTdd {

     private int speed;

   public boolean isBikeOn() {
        return true;

   }


    public  int getSpeed() {

       return speed;
    }

    public int setSpeedByGearOne(int speed) {
         return speed+1;
    }

    public int getSpeedForGearTwo(int speed) {
        if (isBikeOn()) {
            return speed + 2;
        }
        return 0;
    }
    public int setSpeedForGearThree(int speed) {
        if (isBikeOn()) {
            return speed + 3;
        }
        return 0;
    }

    public int setSpeedForGearFour(int speed) {
        if (isBikeOn()) {

            return speed + 4;
        }
        return 0;
    }

    public int setDeAcceleratedSpeedOne(int speed) {
        if (isBikeOn()) {
            return speed - 1;
        }
        return 0;
    }
    public int setDeAcceleratedSpeedByGearTwo(int speed) {
        if (isBikeOn()) {
            return speed - 2;
        }
        return 0;
    }
    public int setDeAcceleratedSpeedByGearThree(int speed) {
        if (isBikeOn()) {
            return speed - 3;
        }
        return 0;
    }
    public int setDeAcceleratedSpeedByGearFour(int speed) {
        if (isBikeOn()) {
       return speed-4;
    }
        return 0;
        }

    public String gearOne(int gear) {
       String result = "";
        if(gear >= 0 && gear <=20 ){
            result = "gear One";
        }
        return result;
    }
     public String gearTwo(int gear) {
         String result = "";
         if(gear >= 21 && gear <=30 ){
             result = "gear Two";
         }
         return result;
     }
     public String gearThree(int gear) {
       String result = "";
       if(gear >= 31 && gear <=40 ) {
           result = "gear Three";
       }
       return result;
       }
       public String gearFour(int gear) {
       String result = "";
       if(gear > 41 ){
           result = "gear Four";

       }
       return result;
       }
     }




