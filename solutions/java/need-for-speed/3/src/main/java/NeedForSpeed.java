class NeedForSpeed {
    private int speed;
    private int batteryDrain;
    private int metersDriven = 0;
    private int totalBattery = 100;

    NeedForSpeed(int speed, int batteryDrain) {
        this.speed = speed;
        this.batteryDrain = batteryDrain;
    }

    public boolean batteryDrained() {
        return (totalBattery < batteryDrain);
    }

    public int distanceDriven() {
        return metersDriven;
    }

    public void drive() {
        if (totalBattery > 0)  {
            metersDriven += speed;
            totalBattery -= batteryDrain;
        }
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(50, 4);
    }
}

class RaceTrack {
    private int distance;

    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        while(car.distanceDriven() < distance && !car.batteryDrained()) {
            car.drive();
        }
        return (car.distanceDriven() >= distance);
    }
}
