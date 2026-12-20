public class Hotel {
    private String name;
    private HotelRoom[] rooms;
    private int count;

    public String getName() { return name; }
    public int getCount() { return count; }
    public int getMaxRooms() { return rooms.length; }
    public boolean isEmpty() { return count == 0; }
    public boolean isFull() { return count == rooms.length; }

    public Hotel(String name, int maxRooms) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Hotel Name Must Not Be Empty");
        }
        if (maxRooms <= 0) {
            throw new IllegalArgumentException("Max Rooms Must Be Positive");
        }
        this.name = name.trim();
        this.rooms = new HotelRoom[maxRooms];
        this.count = 0;
    }

    public boolean add(HotelRoom room) {
        if (room == null) {
            throw new IllegalArgumentException("Room Must Not Be Null");
        }
        if (isFull()) return false;
        rooms[count++] = room;
        return true;
    }
    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    rooms[j] = rooms[j + 1]; // shift left
                }
                rooms[--count] = null;
                return true;
            }
        }
        return false;
    }

    public HotelRoom findById(int id) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getId() == id) return rooms[i];
        }
        return null;
    }
    public HotelRoom findByRoomNumber(int roomNumber) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getRoomNumber() == roomNumber) return rooms[i];
        }
        return null;
    }
    public int countAvailable() {
        int n = 0;
        for (int i = 0; i < count; i++) {
            if (rooms[i].isAvailable()) n++;
        }
        return n;
    }
    public double averagePrice() {
        if (isEmpty()) return 0;
        double sum = 0;
        for (int i = 0; i < count; i++) sum += rooms[i].getPricePerNight();
        return sum / count;
    }
    public HotelRoom mostExpensiveRoom() {
        if (isEmpty()) return null;
        HotelRoom Best = rooms[0];
        for (int i = 1; i < count; i++) {
            if (rooms[i].getPricePerNight() > Best.getPricePerNight()) Best = rooms[i];
        }
        return Best;
    }
    public void printAll() {
        if (isEmpty()) {
            System.out.println("  (The Hotel Has No Rooms)");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println("  " + rooms[i]);
        }
    }
}
