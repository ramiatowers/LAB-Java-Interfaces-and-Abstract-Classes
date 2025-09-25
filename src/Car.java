abstract class Car {
    private static int nextId = 1;
    private final int id;
    private final String vinNumber;
    private final String make;
    private final String model;
    private int mileage;

    protected Car(String vinNumber, String make, String model, int mileage) {
        this.id = nextId++;
        this.vinNumber = vinNumber;
        this.make = make;
        this.model = model;
        this.mileage = mileage;
    }

    public int getId(){
        return id;
    }

    public String getVinNumber() {
        return vinNumber;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getMileage() {
        return mileage;
    }

    @Override
    public String toString() {
        return "ID: "+id+" | VIN: "+vinNumber+" | MAKE: "+ make +" | MODEL: "+model+" | MILEAGE: "+mileage;
    }
}
