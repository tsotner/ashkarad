public class Car {
    String brand;
    String model;
    int year;
    int mileage;
    Engine engine;

    public Car(String brand, String model, int year, int mileage, Engine engine) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.engine = engine;
    }

    @Override
    public String toString() {
        return brand + " " + model +
                " | Year: " + year +
                " | Mileage: " + mileage +
                " | Engine volume: " + engine.volume;
    }
}