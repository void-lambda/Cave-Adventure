
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Events {

    private List<Event> eventList;
    private Random random;

    public Events() {
        eventList = new ArrayList<>();
        random = new Random();
        initEvents();
    }

    private void initEvents() {
        // Events
        eventList.add(new Event(
            "You have encountered a zombie.",
            "Attack",
            "Defend",
            "Run through",
            40
        ));
        eventList.add(new Event(
            "You found a mysterious chest.",
            "Open It",
            "Inspect Carefully",
            "Ignore",
            100
        ));
        eventList.add(new Event(
            "You met a strange trader.",
            "Trade",
            "Raid",
            "Ignore",
            75
        ));
    }

    public Event getRandomEvent() {
        if (eventList.isEmpty()) return null;
        int index = random.nextInt(eventList.size());
        return eventList.get(index);
    }

}
