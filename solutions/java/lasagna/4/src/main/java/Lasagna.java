public class Lasagna {
	private static final int EXPECTED_MIN_IN_OVEN = 40;
	private static final int PREP_TIME_PER_LAYER = 2;
	public int expectedMinutesInOven() {
           return EXPECTED_MIN_IN_OVEN;
        }
	public int remainingMinutesInOven(int actualMinutes) {
	    return expectedMinutesInOven() - actualMinutes;
	}
	public int preparationTimeInMinutes(int numberOfLayers) {
          return numberOfLayers * PREP_TIME_PER_LAYER;
        }   
 	public int totalTimeInMinutes(int numberOfLayers, int numberOfMinutesInOven) {
	  return preparationTimeInMinutes(numberOfLayers) + numberOfMinutesInOven;
        }
}
