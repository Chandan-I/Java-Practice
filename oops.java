class Pen{
    String color;
    String type;//gel or ballpoint

    public void write(){
        System.out.println("Writing something");
    }
    public void printColor(){
        System.out.println(this.color);
        System.out.println(this.type);
    }
}
public class oops {
    public static void main(String[] args) {
        Pen pen1 = new Pen();
        pen1.color = "Blue";
        pen1.type = "Gel";

        pen1.write();
        pen1.printColor();
    }
}
