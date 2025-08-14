import java.util.*;

public class EventQueue {
    private Set<Event> allEvents;
    private Queue<Event> queue;
    private Set<Event> processedEvents;

    public EventQueue() {
        allEvents = new LinkedHashSet<>();
        queue = new LinkedList<>();
        processedEvents = new LinkedHashSet<>();
    }

    public boolean enqueue(Event event) {
        if (allEvents.contains(event)) {
            return false;
        }
        allEvents.add(event);
        queue.offer(event);
        return true;
    }

    public Event dequeue() {
        Event event = queue.poll();
        if (event != null) {
            processedEvents.add(event);
        }
        return event;
    }

    public List<Event> getQueuedEvents() {
        return new ArrayList<>(queue);
    }

    public List<Event> getProcessedEvents() {
        return new ArrayList<>(processedEvents);
    }
}