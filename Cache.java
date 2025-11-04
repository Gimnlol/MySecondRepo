import java.util.ArrayList;

public class Cache<T> {
    private ArrayList<T> items;
    private int max;

    public Cache(int max) {
        this.max = max;
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        items.add(item);
        if (items.size() > max) {
            items.remove(0);
        }
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public boolean exists(T item) {
        return items.contains(item);
    }

    public T getFirst() {
        if (items.isEmpty()) {
            return null;
        }
        return items.get(0);
    }

    public T getLast() {
        if (items.isEmpty()) {
            return null;
        }
        return items.get(items.size() - 1);
    }

    public T getItemByIndex(int i) {
        if (i < 0 || i >= items.size()) {
            return null;
        }
        return items.get(i);
    }
}