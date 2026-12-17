public class Main {
    public static void main(String[] args) throws InterruptedException {
        // 1-3. Create weather station and observers
        WeatherStation station = new WeatherStation();
        CurrentConditionsDisplay display = new CurrentConditionsDisplay();
        TemperatureAlert alert = new TemperatureAlert();

        // 4. Subscribe both components
        station.subscribe(display);
        station.subscribe(alert);

        // 5. First measurement
        System.out.println("--- First measurement ---");
        station.setMeasurements(24.5, 65.0, 1013.2);

        // 6. Second measurement
        System.out.println("--- Second measurement ---");
        station.setMeasurements(32.4, 52.0, 1008.7);

        // 7. Unsubscribe CurrentConditionsDisplay
        station.unsubscribe(display);

        // 8. Third measurement
        System.out.println("--- Third measurement ---");
        station.setMeasurements(35.2, 48.0, 1005.3);

        // Section 8 & 9: Automatic weather data generation
        System.out.println("\n--- Starting automatic generation (Ctrl+C to stop) ---");
        station.subscribe(display);

        WeatherDataGenerator generator = new WeatherDataGenerator();
        while (true) {
            double[] values = generator.getValues();
            station.setMeasurements(values[0], values[1], values[2]);
            Thread.sleep(1000);
        }
    }
}