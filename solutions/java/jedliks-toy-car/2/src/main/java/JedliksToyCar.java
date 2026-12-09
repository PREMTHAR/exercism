public class JedliksToyCar {
    public int initialBattery = 100;
    public int drivenMeters = 0;
    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
	return "Driven " + drivenMeters + " meters";
    }

    public String batteryDisplay() {
	return (initialBattery == 0) ? "Battery empty" : "Battery at " + initialBattery + "%";
    }

    public void drive() {
        if(initialBattery > 0) {
            drivenMeters += 20;
            initialBattery -= 1;
        }
    }
//    public int initialBattery = 100;
//    public int drivenMeters = 0;
//    public static JedliksToyCar buy() {
//        return new JedliksToyCar();
//    }
//
//    public String distanceDisplay() {
//	return (drivenMeters >= 2000) ? "Driven 2000 meters" : "Driven " + drivenMeters + " meters";
//    }
//
//    public String batteryDisplay() {
//	return (initialBattery <= 0) ? "Battery empty" : "Battery at " + initialBattery + "%";
//    }
//
//    public void drive() {
//    drivenMeters += 20;
//    initialBattery -= 1;
//    }
}
