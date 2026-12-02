public class Lasagna {
    int ovenTime = 40;
    public int expectedMinutesInOven() {
        return ovenTime;
    }

    public int remainingMinutesInOven(int mins) {
        return expectedMinutesInOven() - mins;
        
    }

    public int preparationTimeInMinutes(int layers) {
        return layers * 2;
    }

    public int totalTimeInMinutes(int layers, int noOfMins) {
        return preparationTimeInMinutes(layers) + noOfMins;
    }
}
