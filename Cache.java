import java.util.ArrayList;

public class Cache<T> {
    private ArrayList<T> items;
    private int max;

    public Cache(int max) {
        this.max = max;
        this.items = new ArrayList<>();
    }
}