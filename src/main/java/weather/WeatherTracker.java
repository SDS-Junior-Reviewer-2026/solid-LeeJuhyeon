package weather;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WeatherTracker {
    String currentConditions;
    Factory factory;

    public WeatherTracker() {
        factory = new Factory();
    }

    public void setCurrentConditions(String weatherDescription) {
        this.currentConditions = weatherDescription;
        alert();
    }

    private void alert() {
        List<Notifier> notifiers = factory.createNotifier(currentConditions);
        for (Notifier notifier : notifiers) {
            System.out.print(notifier.generateWeatherAlert(currentConditions));
        }

//        if (Objects.equals(weatherDescription, "rainy")) {
//            String alert = phone.generateWeatherAlert(weatherDescription);
//            System.out.print(alert);
//        }
//        if (Objects.equals(weatherDescription, "sunny")) {
//            String alert = email.generateWeatherAlert(weatherDescription);
//            System.out.print(alert);
//        }
    }
}