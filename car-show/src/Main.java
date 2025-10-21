// Main Program
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Vehicle> vehicles = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\nChoose vehicle type to add:");
            System.out.println("1. Car");
            System.out.println("2. Motorcycle");
            System.out.println("3. Truck");
            System.out.println("4. Show all vehicles");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter make: ");
                    String carMake = sc.nextLine();
                    System.out.print("Enter model: ");
                    String carModel = sc.nextLine();
                    System.out.print("Enter year: ");
                    int carYear = sc.nextInt();
                    System.out.print("Enter number of doors: ");
                    int doors = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter fuel type (petrol/diesel/electric): ");
                    String fuel = sc.nextLine();
                    Car car = new Car(carMake, carModel, carYear);
                    car.setNumDoors(doors);
                    car.setFuelType(fuel);
                    vehicles.add(car);
                    break;
                case 2:
                    System.out.print("Enter make: ");
                    String motoMake = sc.nextLine();
                    System.out.print("Enter model: ");
                    String motoModel = sc.nextLine();
                    System.out.print("Enter year: ");
                    int motoYear = sc.nextInt();
                    System.out.print("Enter number of wheels: ");
                    int wheels = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter type (sport/cruiser/off-road): ");
                    String type = sc.nextLine();
                    Motorcycle moto = new Motorcycle(motoMake, motoModel, motoYear);
                    moto.setNumWheels(wheels);
                    moto.setMotorcycleType(type);
                    vehicles.add(moto);
                    break;
                case 3:
                    System.out.print("Enter make: ");
                    String truckMake = sc.nextLine();
                    System.out.print("Enter model: ");
                    String truckModel = sc.nextLine();
                    System.out.print("Enter year: ");
                    int truckYear = sc.nextInt();
                    System.out.print("Enter cargo capacity (tons): ");
                    double cargo = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter transmission type (manual/automatic): ");
                    String trans = sc.nextLine();
                    Truck truck = new Truck(truckMake, truckModel, truckYear);
                    truck.setCargoCapacity(cargo);
                    truck.setTransmissionType(trans);
                    vehicles.add(truck);
                    break;
                case 4:
                    System.out.println("-------------------------------------------------------------");
                    System.out.printf("%-12s %-12s %-8s %-10s %-10s %-10s%n", 
                        "Type", "Make", "Model", "Year", "Extra1", "Extra2");
                    System.out.println("-------------------------------------------------------------");
                    for (Vehicle v : vehicles) {
                        if (v instanceof Car) {
                            Car c = (Car) v;
                            System.out.printf("%-12s %-12s %-8s %-10d %-10s %-10s%n", 
                                "Car", c.getMake(), c.getModel(), c.getYear(), 
                                c.getNumDoors() + " doors", c.getFuelType());
                        } else if (v instanceof Motorcycle) {
                            Motorcycle m = (Motorcycle) v;
                            System.out.printf("%-12s %-12s %-8s %-10d %-10s %-10s%n", 
                                "Motorcycle", m.getMake(), m.getModel(), m.getYear(), 
                                m.getNumWheels() + " wheels", m.getMotorcycleType());
                        } else if (v instanceof Truck) {
                            Truck t = (Truck) v;
                            System.out.printf("%-12s %-12s %-8s %-10d %-10s %-10s%n", 
                                "Truck", t.getMake(), t.getModel(), t.getYear(), 
                                t.getCargoCapacity() + " tons", t.getTransmissionType());
                        }
                    }
                    System.out.println("-------------------------------------------------------------");
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
