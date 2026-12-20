public class HotelRoom {

    private static int nextId = 1;
    private final int id;
    private int roomNumber;
    private String type;
    private double pricePerNight;
    private int capacity;
    private boolean available;

    public void setRoomNumber(int roomNumber) {
        if (roomNumber <= 0) {
            throw new IllegalArgumentException("Room Number Must Be Positive");
        }
        this.roomNumber = roomNumber;
    }
    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price Per Night Must Be Positive");
        }
        this.pricePerNight = pricePerNight;
    }
    public void setCapacity(int capacity) {
        if (capacity < 1 || capacity > 10) {
            throw new IllegalArgumentException("Capacity Must Be Between 1 And 10");
        }
        this.capacity = capacity;
    }
    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Room Type Must Not Be Empty");
        }
        this.type = type.trim();
    }
    public int getId() { return id; }
    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public double getPricePerNight() { return pricePerNight; }
    public int getCapacity() { return capacity; }
    public boolean isAvailable() { return available; }

    public HotelRoom(int roomNumber, String type, double pricePerNight, int capacity) {
        setRoomNumber(roomNumber);
        setType(type);
        setPricePerNight(pricePerNight);
        setCapacity(capacity);
        this.available = true;
        this.id = nextId++;
    }
    public HotelRoom(int roomNumber, double pricePerNight) {
        this(roomNumber, "Standard", pricePerNight, 2);
    }

    private boolean _book() {
        if (!available) return false;
        available = false;
        return true;
    }
    private boolean _checkOut() {
        if (available) return false;
        available = true;
        return true;
    }

    public String book(){
        return (_book())? "Room " + roomNumber + " Is Booked": "Room " + roomNumber + " Is Not Available";
    }
    public String checkOut(){
        return (_checkOut())? "Room " + roomNumber + " Is Checked Out": "Room " + roomNumber + " Is Not Checked Out Because It Is Available";
    }

    public void applyDiscount(double percent) {
        if (percent <= 0 || percent > 90) {
            throw new IllegalArgumentException("Discount Must Be Between 0 And 90 Percent");
        }
        pricePerNight = pricePerNight * (100 - percent) / 100;
    }

    public double calculateCost(int nights) {
        if (nights <= 0) {
            throw new IllegalArgumentException("Nights Must Be Positive");
        }
        return pricePerNight * nights;
    }

    @Override
    public String toString() {
        return "Room{ID= " + id + ", Number= " + roomNumber + ", Type= " + type
                + ", Price= " + String.format("%.2f", pricePerNight)
                + ", Capacity= " + capacity
                + ", " + (available ? "Available" : "Booked") + "}";
    }
}
