public interface WeatherSubject {
    void subscribe(WeatherObserver observer);
    void unsubscribe(WeatherObserver observer);
    void notifyObservers();
}