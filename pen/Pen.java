class Pen {
    private Ink ink;
    private Nib nib;
    private boolean isOpen;

    public Pen(Ink ink, Nib nib) {
        this.ink = ink;
        this.nib = nib;
        this.isOpen = false;
    }

    public void start() {
        isOpen = true;
        System.out.println("Pen is ready to write.");
    }

    public void write(String text) {
        if (!isOpen) {
            System.out.println("Pen is closed. Open it first.");
            return;
        }

        if (!ink.hasInk()) {
            System.out.println("No ink. Please refill.");
            return;
        }

        ink.use(text.length());
        nib.write(text);
    }

    public void close() {
        isOpen = false;
        System.out.println("Pen closed.");
    }

    public void refill() {
        ink.refill();
    }
}