//Motorcycle Class
public class Motorcycle implements Vehicle, MotorVehicle {
    private String make, model, motorcycleType;
    private int year, numWheels;

    public Motorcycle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public void setNumWheels(int wheels) { numWheels = wheels; }
    public int getNumWheels() { return numWheels; }
    public void setMotorcycleType(String type) { motorcycleType = type; }
    public String getMotorcycleType() { return motorcycleType; }
}
