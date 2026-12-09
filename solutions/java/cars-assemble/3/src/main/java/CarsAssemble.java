public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        if(speed <= 4) {
            return speed * 221;
        } else if (speed <= 8) {
            return speed * 221 * 0.9;
        } else if (speed == 9) {
            return speed * 221 * 0.8;
        } else if (speed == 10) {
            return speed * 221 * 0.77;
        } else {
            return 0;
        }
//	double productionRatePerHour = 0;
//	if (speed >=1 && speed <=4) {
//	  productionRatePerHour = speed * 221;
// 	  return productionRatePerHour;
//	} else if (speed >= 5 && speed <= 8) {
//	  productionRatePerHour = 0.9 * speed * 221;
//          return productionRatePerHour;
//	} else if (speed == 9) {
//	  productionRatePerHour = 0.8 * speed * 221;
//          return productionRatePerHour;
// 	} else if (speed == 10) {
//	  productionRatePerHour = 0.77 * speed * 221;
//          return productionRatePerHour;
//	}
//	return productionRatePerHour;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) productionRatePerHour(speed) / 60;
//	int workingItemsPerMinute = 0;
//    double productionRatePerMinute = 221.0/60;
//        if (speed >=1 && speed <=4) {
//          workingItemsPerMinute = (int)(speed * productionRatePerMinute);
//          return workingItemsPerMinute;
//        } else if (speed >= 5 && speed <= 8) {
//          workingItemsPerMinute = (int)(0.9 * speed * productionRatePerMinute);
//          return workingItemsPerMinute;
//        } else if (speed == 9) {
//          workingItemsPerMinute = (int)(0.8 * speed * productionRatePerMinute);
//          return workingItemsPerMinute;
//        } else if (speed == 10) {
//          workingItemsPerMinute = (int)(0.77 * speed * productionRatePerMinute);
//          return workingItemsPerMinute;
//        }
//	return workingItemsPerMinute;
    }
}
