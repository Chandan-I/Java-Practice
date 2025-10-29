class Student{
    String Name;
    int age;
    public void printInfo(){
        System.out.println(this.Name);
        System.out.println(this.age);
    }
}
public class oops1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.Name = "Chandan Raj";
        s.age = 21;
        s.printInfo();
    }
}
