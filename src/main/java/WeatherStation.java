import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements WeatherSubject {
    private final List<WeatherObserver> observers = new ArrayList<>();
    private double temperature;
    private double humidity;
    private double pressure;

    @Override
    public void subscribe(WeatherObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(WeatherObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        // Iterate over a copy to avoid issues if an observer modifies subscriptions during update
        for (WeatherObserver observer : new ArrayList<>(observers)) {
            observer.update(temperature, humidity, pressure);
        }
    }

    public void setMeasurements(double temperature,
                                double humidity,
                                double pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        notifyObservers();
    }
}