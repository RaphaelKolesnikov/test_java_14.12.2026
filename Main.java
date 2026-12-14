import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Delivery delivery = new Delivery();

        Parcel p1 = new Parcel("TR-001", "Москва", 1500, 50000, false);
        Parcel p2 = new Parcel("TR-002", "Казань", 3200, 90000, false);
        Parcel p3 = new Parcel("TR-003", "Москва", 800, 30000, true);
        Parcel p4 = new Parcel("TR-004", "Казань", 5000, 120000, false);
        Parcel p5 = new Parcel("TR-005", "Санкт-Петербург", 2200, 70000, true);
        Parcel p6 = new Parcel("TR-006", "Москва", 4100, 100000, false);

        delivery.add(p1);
        delivery.add(p2);
        delivery.add(p3);
        delivery.add(p4);
        delivery.add(p5);
        delivery.add(p6);

        // find
        System.out.println("Поиск TR-002: " + delivery.findByTrackNumber("TR-002"));
        System.out.println("Поиск TR-999: " + delivery.findByTrackNumber("TR-999"));

        // remove
        System.out.println("Удалить TR-003: " + delivery.remove("TR-003"));
        System.out.println("Удалить TR-999: " + delivery.remove("TR-999"));

        // getAll
        System.out.println("Все посылки:");
        delivery.getAll().forEach(System.out::println);

        // undeliveredTo
        System.out.println("Недоставленные в Москву (по весу, тяжёлые→лёгкие): "
                + delivery.undeliveredTo("Москва"));

        // groupByCity
        System.out.println("Группировка по городам:");
        Map<String, List<Parcel>> grouped = delivery.groupByCity();
        grouped.forEach((city, list) -> System.out.println("  " + city + " -> " + list));

        // некорректные данные в конструкторе
        try {
            new Parcel("", "Москва", 1000, 50000, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка конструктора: " + e.getMessage());
        }

        try {
            new Parcel("TR-007", "Москва", -10, 50000, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка конструктора: " + e.getMessage());
        }

        // добавление дубликата
        try {
            Parcel duplicate = new Parcel("TR-001", "Казань", 1000, 40000, false);
            delivery.add(duplicate);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }
    }
}