import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main (String[] arg) {
        // Crear lists de coches con los objetos dentro
        List<Car> cars = new ArrayList<>();
        cars.add(new Sedan("VINSDN001", "Toyota", "Camry", 24500));
        cars.add(new Sedan("VINSDN002", "Honda", "Accord", 18350));
        cars.add(new UtilityVehicle("VINUTL001", "Subaru", "Outback", 22100, true));
        cars.add(new UtilityVehicle("VINUTL002", "Dacia", "Duster", 12600, false));
        cars.add(new Truck("VINTRK001", "Ford", "F-150", 34000, 5000));
        cars.add(new Truck("VINTRK002", "Mercedes-Benz", "Actros", 120000, 18000));
        System.out.println("---------- \nCARS INVENTORY:\n");
        cars.forEach(System.out::println);
        System.out.println("----------");
    }
}
