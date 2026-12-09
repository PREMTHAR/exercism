    import java.util.List;
    import java.util.Comparator;

public class TestTrack {

    public static List<ProductionRemoteControlCar> rankList;

    public static void race(RemoteControlCar car) {
        car.drive();
    }

    public static List<ProductionRemoteControlCar> getRankedCars(List<ProductionRemoteControlCar> cars) {
        //rankList.add(cars); 
        cars.sort(null);
        return cars;
    }
}
