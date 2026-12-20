public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Astana IT Hotel", 4);

        System.out.println("Hotel Name: " + hotel.getName());
        System.out.println("Max Rooms: " + hotel.getMaxRooms());
        System.out.println("Rooms Now: " + hotel.getCount());
        System.out.println("Is Empty? " + hotel.isEmpty());
        hotel.printAll();
        System.out.println("Average Price: " + hotel.averagePrice());
        System.out.println("Most Expensive: " + hotel.mostExpensiveRoom());
        System.out.println("Remove Id 1: " + hotel.removeById(1));

        HotelRoom R1 = new HotelRoom(101, "Standard", 40.0, 2);
        HotelRoom R2 = new HotelRoom(102, "Deluxe", 90.0, 3);
        HotelRoom R3 = new HotelRoom(201, 55.5);   // second constructor (uses this(...))
        HotelRoom R4 = new HotelRoom(202, "Suite", 150.0, 4);

        System.out.println("Add R1: " + hotel.add(R1));
        System.out.println("Add R2: " + hotel.add(R2));
        System.out.println("Add R3: " + hotel.add(R3));
        System.out.println("Add R4: " + hotel.add(R4));
        System.out.println("Add R5: " + hotel.add(new HotelRoom(301, 60.0)));
        System.out.println("Is Full? " + hotel.isFull());
        System.out.println("Rooms Now: " + hotel.getCount());

        hotel.printAll();

        System.out.println("Room R2 -> Id: " + R2.getId() + ", Number: " + R2.getRoomNumber()
                + ", Type: " + R2.getType() + ", Price: " + R2.getPricePerNight()
                + ", Capacity: " + R2.getCapacity() + ", Available: " + R2.isAvailable());

        System.out.println(R2.book());
        System.out.println(R2.book());
        System.out.println(R2.checkOut());
        System.out.println(R2.checkOut());
        System.out.println("Cost Of 3 Nights In Room 101: " + R1.calculateCost(3));
        R1.applyDiscount(10);
        System.out.println("Room 101 After 10% Discount: " + R1);
        R2.book();
        R4.book();

        R3.setType("Economy");
        R3.setCapacity(3);
        R3.setPricePerNight(60.0);
        R3.setRoomNumber(210);
        System.out.println("Room R3 : " + R3);

        System.out.println("Find By Id 2: " + hotel.findById(2));
        System.out.println("Find By Room Number 202: " + hotel.findByRoomNumber(202));
        System.out.println("Find By Id 99: " + hotel.findById(99));
        System.out.println("Find By Room Number 999: " + hotel.findByRoomNumber(999));

        System.out.println("Available Rooms: " + hotel.countAvailable());
        System.out.printf("Average Price: %.2f%n", hotel.averagePrice());
        System.out.println("Most Expensive Room: " + hotel.mostExpensiveRoom());

        System.out.println("Remove Id 2: " + hotel.removeById(2));
        System.out.println("Remove Id 2 Again: " + hotel.removeById(2));
        System.out.println("Rooms Now: " + hotel.getCount());
        hotel.printAll();

        try {
            new HotelRoom(-5, "Standard", 40.0, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            new HotelRoom(105, "Standard", 0, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            R1.setCapacity(50);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            R1.applyDiscount(100);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            R1.calculateCost(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            hotel.add(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            new Hotel("", 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}