import java.util.Objects;

public final class Event {
    private final int time;
    private final int id;

    public Event(int time, int id) {
        this.time = time;
        this.id = id;
    }

    public int getTime() { return time; }
    public int getId() { return id; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Event)) return false;
        Event e = (Event) other;
        return time == e.time && id == e.id;
    }

    @Override
    public int hashCode() { return Objects.hash(time, id); }

    @Override
    public String toString() { return "(" + time + ", " + id + ")"; }
}
