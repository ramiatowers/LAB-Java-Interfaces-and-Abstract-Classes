import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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

        // Imprimir listado de coches
        System.out.println("---------- \nCARS INVENTORY:\n");
        cars.forEach(System.out::println);
        System.out.println("----------");

        // Crear lists de películas con los objetos dentro
        List<Video> videos = new ArrayList<>();
        videos.add(new TvSeries("Breaking Bad", 47, 120));
        videos.add(new TvSeries("Stranger Things", 51, 70));
        videos.add(new TvSeries("The Crown", 58, 50));
        videos.add(new Movie("Inception", 148, 6.2));
        videos.add(new Movie("Spirited Away", 125, 3.8));
        videos.add(new Movie("The Godfather", 175, 9.5));

        // Imprimir listado de vídeos
        System.out.println("---------- \nVIDEOS INVENTORY:\n");
        for (Video v : videos) {
            System.out.printf("ID %d | %s | %d min%n", v.getId(), v.getTitle(), v.getDuration());
        }
        System.out.println("----------\n");

        // Obtener la información completa de un vídeo en particular
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Ingresa el ID del vídeo para conocer su info completa | Pulsa 's' para salir");
            String answer = sc.nextLine().trim();
            if (answer.equalsIgnoreCase("s")) {
                System.out.println("Hasta la próxima");
                break;
            }
            try {
                int id = Integer.parseInt(answer);
                Video selected = findById(videos, id);
                if (selected != null) {
                    System.out.println("\nDETALLE DEL VÍDEO:\n" + selected.getInfo());
                } else {
                    System.out.println("NO EXISTE UN VÍDEO CON ID: " + id);
                }
            } catch (NumberFormatException e){
                System.out.println("Por favor, ingresa un número válido o 's' para salir.");
            }
        }
    }

    public static Video findById(List<Video> videos, int id){
        for (Video v : videos) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }
}