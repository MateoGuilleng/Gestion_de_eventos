public class Event {
    private String name;
    private int timeMs;

    public Event(String name, int timeMs) {
        this.name = name;
        this.timeMs = timeMs;
    }

    public String getName() {
        return name;
    }

    public int getTimeMs() {
        return timeMs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Event)) return false;
        Event event = (Event) o;
        return name.equals(event.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return "{" + name + ", " + timeMs + "ms}";
    }
}