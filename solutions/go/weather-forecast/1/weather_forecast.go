// Package weather provides information about the weather condition of particular city.
package weather

var (
// CurrentCondition got information about current weather information.
	CurrentCondition string
// CurrentLocation got information for which location (city / country) providing weather conditions.
	CurrentLocation  string
)

// Forecast function got two arguments as input city and condition and returns weather condition as output.
func Forecast(city, condition string) string {
	CurrentLocation, CurrentCondition = city, condition
	return CurrentLocation + " - current weather condition: " + CurrentCondition
}
