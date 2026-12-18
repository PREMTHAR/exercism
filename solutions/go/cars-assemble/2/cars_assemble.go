package cars

const (
	minutesPerhr = 60
	carsPerGroup = 10
	costPerGroup = 95000
	costPerIndividual = 10000
)

// CalculateWorkingCarsPerHour calculates how many working cars are
// produced by the assembly line every hour.
func CalculateWorkingCarsPerHour(productionRate int, successRate float64) float64 {
	return successRate/100 * float64(productionRate);
}

// CalculateWorkingCarsPerMinute calculates how many working cars are
// produced by the assembly line every minute.
func CalculateWorkingCarsPerMinute(productionRate int, successRate float64) int {	
	return int(CalculateWorkingCarsPerHour(productionRate, successRate)) / minutesPerhr	;
}

// CalculateCost works out the cost of producing the give		n number of cars.
func CalculateCost(carsCount int) uint {
	return uint(((carsCount / carsPerGroup) * costPerGroup ) + (carsCount % carsPerGroup * costPerIndividual));
}
