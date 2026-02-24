package transport;

public class TransportInfo {
    public static void main(String[] args) {
        Transport transport=new Transport();

        Car car=new Car();
        car.transportsAction();
        car.fuel();
        System.out.println( );

        Plane plane=new Plane();
        plane.transportsAction();
        plane.fuel();
        System.out.println( );

        Boat boat=new Boat();
        boat.transportsAction();
        boat.fuel();
        System.out.println( );
    }
}

