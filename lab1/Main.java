package lab1;
public class Main {
    public static void main(String[] args){
        Transport car = new Car("Porshe");
        Transport plane = new Plane("Mriia");
        Transport ship = new Ship("Yamato");

        double distance = 100;

        System.out.println(car.getName() + "\nSpeed: " + car.getSpeed() + " km/h" + "\nDistance: " + distance + " km" + "\nCalculated time: " + String.format("%.2f", car.calculateTime(distance)) + " h");
        System.out.println("\n---------------------------------------------\n");
        System.out.println(plane.getName() + "\nSpeed: " + plane.getSpeed() + " km/h" + "\nDistance: " + distance + " km" + "\nCalculated time: " + String.format("%.2f", plane.calculateTime(distance)) + " h");
        System.out.println("\n---------------------------------------------\n");
        System.out.println(ship.getName() + "\nSpeed: " + ship.getSpeed() + " km/h" + "\nDistance: " + distance + " km" + "\nCalculated time: " + String.format("%.2f", ship.calculateTime(distance)) + " h");
        System.out.println("\n---------------------------------------------\n");
    }
}

