class Ink {
    private int level;
    private int capacity;

    public Ink(int capacity) {
        this.capacity = capacity;
        this.level = capacity;
    }

    public boolean hasInk() {
        return level > 0;
    }

    public void use(int amount) {
        level = Math.max(0, level - amount);
    }

    public void refill() {
        level = capacity;
        System.out.println("Ink refilled.");
    }
}