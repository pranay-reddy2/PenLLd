public class Main {
    public static void main(String[] args) {
        Ink ink = new Ink(100);
        Nib nib = new Nib("Ballpoint");
        Pen pen = new Pen(ink, nib);

        pen.start();
        pen.write("Hello World");
        pen.write("LLD is fun!");
        pen.close();

        pen.refill();
        pen.start();
        pen.write("Writing again after refill");
    }
}