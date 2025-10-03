package lab1;

public abstract class Transport {
    protected String name;
    protected double speed;

    public Transport(String name, double speed) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public double getSpeed() {
        return speed;
    }

    public double calculateTime(double distance) {
        if (speed <= 0) return 0;
        return distance / speed;
    }
}
