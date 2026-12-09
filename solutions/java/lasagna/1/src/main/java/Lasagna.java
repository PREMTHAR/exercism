public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
	public int expectedMinutesInOven() {
           return 40;
        }
    // TODO: define the 'remainingMinutesInOven()' method
	public int remainingMinutesInOven(int actualMinutes) {
            // int expectedMinutesInOven = new Lasagna.expectedMinutesInOven();
	 return 40  - actualMinutes;
	}
    // TODO: define the 'preparationTimeInMinutes()' method
	public int preparationTimeInMinutes(int numberOfLayers) {
          return numberOfLayers * 2;
        }   
    // TODO: define the 'totalTimeInMinutes()' method
 	public int totalTimeInMinutes(int numberOfLayers, int numberOfMinutesInOven) {
	 // int totalPreparationTime = new Lasagna.preparationTimeInMinutes(numberOfLayers);
 	  // int totalOvenMinutes = new Lasagna.expectedMinutesInOven();
	  return (numberOfLayers * 2) + numberOfMinutesInOven;
        }
}
