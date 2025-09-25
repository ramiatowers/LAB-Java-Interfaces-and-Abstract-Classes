public class Truck extends Car {
    private int towingCapacity;

    public Truck(String vinNumber, String make, String model, int mileage, int towingCapacity) {
        super(vinNumber, make, model, mileage);
        this.towingCapacity = towingCapacity;
    }

    public double getTowingCapacity() {
        return towingCapacity;
    }

    @Override
    public String toString() {
        return "ID: "+getId()+" | VIN: "+getVinNumber()+" | MAKE: "+getMake()+" | MODEL: "+getModel()+" | MILEAGE: "+getMileage()+" | Towing: "+getTowingCapacity();
    }
}
