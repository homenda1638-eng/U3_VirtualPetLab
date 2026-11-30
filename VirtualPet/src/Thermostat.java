public class Thermostat {
    private static int lowestTemp;
    private static int highestTemp;

    private int initialTemp;
    private int variability;
    private int currentTemp;

    public Thermostat(int initialTemp, int variability) {
        this.initialTemp = initialTemp;
        this.variability = variability;
        currentTemp = initialTemp;
        lowestTemp = initialTemp;
        highestTemp = initialTemp;
    }

    public boolean adjust(int num) {
        if (currentTemp + num >= initialTemp - variability && currentTemp + num <= initialTemp + variability) {
            currentTemp += num;
        } else {
            return false;
        }

        if (highestTemp < currentTemp) {
            highestTemp = currentTemp;
        }
        if (lowestTemp > currentTemp) {
            lowestTemp = currentTemp;
        }
        return true;
    }

    public static int getLowestTemp() {
        return lowestTemp;
    }

    public static int getHighestTemp() {
        return highestTemp;
    }
}

