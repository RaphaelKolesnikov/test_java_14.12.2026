import java.util.Objects;

public class Parcel {
    private final String trackNumber;
    private final String city;
    private final int weightGrams;
    private final long priceKopecks;
    private final boolean delivered;

    public Parcel(String trackNumber, String city, int weightGrams, long priceKopecks, boolean delivered) {
        if (trackNumber == null || trackNumber.isBlank()) {
            throw new IllegalArgumentException("Трек-номер не может быть пустым");
        }
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("Город назначения не может быть пустым");
        }
        if (weightGrams <= 0) {
            throw new IllegalArgumentException("Вес должен быть больше 0: " + weightGrams);
        }
        if (priceKopecks <= 0) {
            throw new IllegalArgumentException("Стоимость должна быть больше 0: " + priceKopecks);
        }
        this.trackNumber = trackNumber;
        this.city = city;
        this.weightGrams = weightGrams;
        this.priceKopecks = priceKopecks;
        this.delivered = delivered;
    }

    public String getTrackNumber() { return trackNumber; }
    public String getCity() { return city; }
    public int getWeightGrams() { return weightGrams; }
    public long getPriceKopecks() { return priceKopecks; }
    public boolean isDelivered() { return delivered; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Parcel)) return false;
        Parcel parcel = (Parcel) o;
        return Objects.equals(trackNumber, parcel.trackNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(trackNumber);
    }

    @Override
    public String toString() {
        return "Parcel{" +
                "trackNumber='" + trackNumber + '\'' +
                ", city='" + city + '\'' +
                ", weightGrams=" + weightGrams +
                ", priceKopecks=" + priceKopecks +
                ", delivered=" + delivered +
                '}';
    }
}