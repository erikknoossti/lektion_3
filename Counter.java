package Lektion_3;

public class Counter {

    private final int id;
    private final int value;

    // Constructor
    public Counter(int id, int value) {
        this.id = id;
        this.value = value;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getValue() {
        return value;
    }
}