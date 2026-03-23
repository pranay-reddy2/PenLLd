class Nib {
    private String type;

    public Nib(String type) {
        this.type = type;
    }

    public void write(String text) {
        System.out.println("Writing with " + type + " nib: " + text);
    }
}