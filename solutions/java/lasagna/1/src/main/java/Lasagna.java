public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    int ovenTime = 40;
    public int expectedMinutesInOven() {
        return ovenTime;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int mins) {
        return expectedMinutesInOven() - mins;
        
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layers) {
        return layers * 2;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layers, int noOfMins) {
        return preparationTimeInMinutes(layers) + noOfMins;
    }
}
