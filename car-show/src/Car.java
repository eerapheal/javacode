//Car Class
public class Car implements Vehicle, CarVehicle {
    private String make, model, fuelType;
    private int year, numDoors;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public void setNumDoors(int doors) { numDoors = doors; }
    public int getNumDoors() { return numDoors; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }
    public String getFuelType() { return fuelType; }
}
