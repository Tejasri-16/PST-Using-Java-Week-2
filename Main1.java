import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

class Event {
    String name;
    LocalDate date;

    Event(String name, LocalDate date) {
        this.name = name;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }
}

public class Main1{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Event> events = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            String dateStr = sc.next();
            LocalDate date = LocalDate.parse(dateStr);   // yyyy-MM-dd
            events.add(new Event(name, date));
        }

        int month = sc.nextInt(); // month to filter

        // 1️⃣ Sort events by date
        List<Event> sorted = events.stream()
                .sorted(Comparator.comparing(Event::getDate))
                .collect(Collectors.toList());

        // Print sorted event names
        sorted.stream()
                .map(Event::getName)
                .forEach(e -> System.out.print(e + " "));
        System.out.println();

        // 2️⃣ Find earliest and latest events
        Event earliest = Collections.min(events, Comparator.comparing(Event::getDate));
        Event latest = Collections.max(events, Comparator.comparing(Event::getDate));

        System.out.println(earliest.getName());
        System.out.println(latest.getName());

        // 3️⃣ Filter events of given month
        List<String> monthEvents = events.stream()
                .filter(e -> e.getDate().getMonthValue() == month)
                .map(Event::getName)
                .collect(Collectors.toList());

        System.out.println(String.join(" ", monthEvents));
    }
}
