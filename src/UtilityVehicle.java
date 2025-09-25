public class UtilityVehicle extends Car {
    private boolean fourWheelDrive;

    public UtilityVehicle (String vinNumber, String make, String model, int mileage, boolean fourWheelDrive) {
        super (vinNumber, make, model, mileage);
        this.fourWheelDrive = fourWheelDrive;
    }

    public boolean isFourWheelDrive() {
        return fourWheelDrive;
    }

    @Override
    public String toString() {
        return "ID: "+getId()+" | VIN: "+getVinNumber()+" | MAKE: "+getMake()+" | MODEL: "+getModel()+" | MILEAGE: "+getMileage()+" | 4X4: "+ isFourWheelDrive();
    }
}
