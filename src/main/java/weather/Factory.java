package weather;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Factory {
    public List<Notifier> createNotifier(String weatherDescription) {
        ArrayList<Notifier> notifiers = new ArrayList<>();
        if (Objects.equals(weatherDescription, "rainy")) {
            notifiers.add(new Phone());
        }
        if (Objects.equals(weatherDescription, "sunny")) {
            notifiers.add(new Phone());
        }
        return notifiers;
    }

}
