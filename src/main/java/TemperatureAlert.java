public class TemperatureAlert implements WeatherObserver {
    public void checkTemperature(double temperature) {
        if (temperature > 30) {
            System.out.println(
                    "WARNING: Temperature high: " + temperature + " °C"
            );
        }
    }

    @Override
    public void update(double temperature, double humidity, double pressure) {
        checkTemperature(temperature);
    }
}