import java.util.*;
import java.util.stream.Collectors;

public class Delivery {
    private final Map<String, Parcel> parcels = new HashMap<>();

    public void add(Parcel x) {
        if (x == null) {
            throw new IllegalArgumentException("Посылка не может быть null");
        }
        if (parcels.containsKey(x.getTrackNumber())) {
            throw new IllegalArgumentException(
                    "Посылка с трек-номером уже существует: " + x.getTrackNumber());
        }
        parcels.put(x.getTrackNumber(), x);
    }

    public Optional<Parcel> findByTrackNumber(String trackNumber) {
        return Optional.ofNullable(parcels.get(trackNumber));
    }

    public boolean remove(String trackNumber) {
        return parcels.remove(trackNumber) != null;
    }

    public List<Parcel> getAll() {
        return new ArrayList<>(parcels.values());
    }

    // Stream API
    public List<String> undeliveredTo(String city) {
        return parcels.values().stream()
                .filter(p -> !p.isDelivered())
                .filter(p -> p.getCity().equals(city))
                .sorted(Comparator.comparingInt(Parcel::getWeightGrams).reversed())
                .map(Parcel::getTrackNumber)
                .collect(Collectors.toList());
    }

    public Map<String, List<Parcel>> groupByCity() {
        return parcels.values().stream()
                .collect(Collectors.groupingBy(Parcel::getCity));
    }
}