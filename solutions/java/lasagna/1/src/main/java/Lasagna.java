public class Lasagna {
    // expected cooking time: 40 minutes
    public int expectedMinutesInOven(){
        return 40;
    }

    // remaining minutes: expected cook time of 40 minutes less time in over so far
    public int remainingMinutesInOven(int actual){
        return expectedMinutesInOven() - actual;
    }

    // prep time in minutes: 2 minutes per layer
    public int preparationTimeInMinutes(int layers){
        return layers * 2;
    }

    // total time spent working; layer prep + time in oven
    public int totalTimeInMinutes(int layers, int actual){
        return (layers * 2) + actual;
    }
}
