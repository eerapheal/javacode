//TruckVehicle Interface
public interface TruckVehicle {
    void setCargoCapacity(double tons);
    double getCargoCapacity();
    void setTransmissionType(String type); // "manual", "automatic"
    String getTransmissionType();
}
