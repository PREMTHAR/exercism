public class CarsAssemble {

    public double productionRatePerHour(int speed) {
	double productionRatePerHour = 0;
	if (speed >=1 && speed <=4) {
	  productionRatePerHour = speed * 221;
 	  return productionRatePerHour;
	} else if (speed >= 5 && speed <= 8) {
	  productionRatePerHour = 0.9 * speed * 221;
          return productionRatePerHour;
	} else if (speed == 9) {
	  productionRatePerHour = 0.8 * speed * 221;
          return productionRatePerHour;
 	} else if (speed == 10) {
	  productionRatePerHour = 0.77 * speed * 221;
          return productionRatePerHour;
	}
	return productionRatePerHour;
        //throw new UnsupportedOperationException("Please implement the CarsAssemble.productionRatePerHour() method");
    }

    public int workingItemsPerMinute(int speed) {
	int productionRatePerHour = 0;
        double productionRatePerMinute = 221.0/60;
        if (speed >=1 && speed <=4) {
          productionRatePerHour = (int)(speed * productionRatePerMinute);
          return productionRatePerHour;
        } else if (speed >= 5 && speed <= 8) {
          productionRatePerHour = (int)(0.9 * speed * productionRatePerMinute);
          return productionRatePerHour;
        } else if (speed == 9) {
          productionRatePerHour = (int)(0.8 * speed * productionRatePerMinute);
          return productionRatePerHour;
        } else if (speed == 10) {
          productionRatePerHour = (int)(0.77 * speed * productionRatePerMinute);
          return productionRatePerHour;
        }
	return productionRatePerHour;
        //throw new UnsupportedOperationException("Please implement the CarsAssemble.workingItemsPerMinute() method");
    }
}
