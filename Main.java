public class Main {

    public static void main(String[] args) {
        Car car1 = new Car();

        car1.setNo(1234);
        car1.run(70);
        car1.display();

        System.out.println("----停止----");

        car1.stop(0);
        car1.display();
    }
}