public abstract class Vehicle {

    protected String vehicleNumber;
    protected String ownerName;
    protected long entryTime;
    protected String slotNumber;

    public Vehicle(String vehicleNumber, String ownerName, String slotNumber) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.slotNumber = slotNumber;
        this.entryTime = System.currentTimeMillis();
    }

    public abstract double calculateFee(long exitTime);

    public abstract String getType();

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public long getEntryTimeRaw() {
        return entryTime;
    }

    public String getEntryTime() {
        java.text.SimpleDateFormat sdf =
                new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        return sdf.format(new java.util.Date(entryTime));
    }
}