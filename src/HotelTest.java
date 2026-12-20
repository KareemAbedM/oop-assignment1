public class HotelTest {
    public static void main(String[] args) {

        //Normal

        HotelRoom room = new HotelRoom(101, "Deluxe", 100.0, 3);
        check("Fields Are Saved", room.getRoomNumber() == 101
                && room.getType().equals("Deluxe") && room.getPricePerNight() == 100.0
                && room.getCapacity() == 3);
        check("New Room Is Available", room.isAvailable());
        check("Book() Books A Free Room",
                room.book().equals("Room 101 Is Booked") && !room.isAvailable());
        check("Book() Refuses A Booked Room",
                room.book().equals("Room 101 Is Not Available"));
        check("CheckOut() Frees A Booked Room",
                room.checkOut().equals("Room 101 Is Checked Out") && room.isAvailable());
        HotelRoom a = new HotelRoom(1, 10.0);
        HotelRoom b = new HotelRoom(2, 10.0);
        check("IDs Are Unique And Increasing", b.getId() == a.getId() + 1);
        check("Second Constructor Uses Default Type And Capacity",
                a.getType().equals("Standard") && a.getCapacity() == 2);
        HotelRoom c = new HotelRoom(3, "Suite", 200.0, 4);
        c.applyDiscount(25);
        check("25% Discount On 200 Gives 150", c.getPricePerNight() == 150.0);
        check("Cost Of 2 Nights At 150 Is 300", c.calculateCost(2) == 300.0);
        c.setType("  Family ");
        check("SetType Trims Spaces", c.getType().equals("Family"));
        Hotel hotel = new Hotel("Test", 3);
        HotelRoom r1 = new HotelRoom(10, 50.0);
        HotelRoom r2 = new HotelRoom(11, 70.0);
        hotel.add(r1);
        hotel.add(r2);
        check("Average Price Of 50 And 70 Is 60", hotel.averagePrice() == 60.0);
        check("Most Expensive Room Is Found", hotel.mostExpensiveRoom() == r2);
        check("FindById Returns The Right Room", hotel.findById(r2.getId()) == r2);
        check("FindByRoomNumber Returns The Right Room", hotel.findByRoomNumber(10) == r1);
        r1.book();
        check("CountAvailable Counts Only Free Rooms", hotel.countAvailable() == 1);
        check("RemoveById Removes The Room",
                hotel.removeById(r1.getId()) && hotel.getCount() == 1);

        //Boundary

        check("Capacity 1 Is Accepted",
                new HotelRoom(5, "Single", 20.0, 1).getCapacity() == 1);
        check("Capacity 10 Is Accepted",
                new HotelRoom(6, "Hall", 20.0, 10).getCapacity() == 10);
        check("Smallest Valid Room Number 1 Is Accepted",
                new HotelRoom(1, "Single", 20.0, 1).getRoomNumber() == 1);
        Hotel full = new Hotel("Full", 1);
        full.add(new HotelRoom(7, 30.0));
        check("Hotel Is Full After Adding To Max", full.isFull());
        check("Add To A Full Hotel Returns False", !full.add(new HotelRoom(8, 30.0)));
        Hotel empty = new Hotel("Empty", 3);
        check("New Hotel Is Empty", empty.isEmpty());
        check("Average Price Of Empty Hotel Is 0", empty.averagePrice() == 0);
        check("Remove From Empty Hotel Returns False", !empty.removeById(1));
        check("Most Expensive Room Of Empty Hotel Is Null",
                empty.mostExpensiveRoom() == null);
        check("FindById On Empty Hotel Returns Null", empty.findById(1) == null);

        //Invalid

        checkThrows("Invalid: Negative Room Number Is Rejected",
                () -> new HotelRoom(-1, "Standard", 40.0, 2));
        checkThrows("Invalid: Room Number 0 Is Rejected",
                () -> new HotelRoom(0, "Standard", 40.0, 2));
        checkThrows("Invalid: Price 0 Is Rejected",
                () -> new HotelRoom(1, "Standard", 0, 2));
        checkThrows("Capacity 0 Is Rejected",
                () -> new HotelRoom(1, "Standard", 40.0, 0));
        checkThrows("Capacity 11 Is Rejected",
                () -> new HotelRoom(1, "Standard", 40.0, 11));
        checkThrows("Empty Type Is Rejected",
                () -> new HotelRoom(1, "  ", 40.0, 2));
        checkThrows("Null Type Is Rejected",
                () -> new HotelRoom(1, null, 40.0, 2));
        checkThrows("SetCapacity(50) Is Rejected", () -> a.setCapacity(50));
        checkThrows("Discount 100% Is Rejected", () -> a.applyDiscount(100));
        checkThrows("Discount 0% Is Rejected", () -> a.applyDiscount(0));
        checkThrows("0 Nights Is Rejected", () -> a.calculateCost(0));
        checkThrows("Hotel With 0 Max Rooms Is Rejected", () -> new Hotel("X", 0));
        checkThrows("Hotel With Empty Name Is Rejected", () -> new Hotel(" ", 5));
        checkThrows("Adding Null Room Is Rejected", () -> hotel.add(null));
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }

    private static void checkThrows(String name, Runnable action) {
        try {
            action.run();
            check(name, false);   // no exception -> FAIL
        } catch (IllegalArgumentException e) {
            check(name, true);    // exception -> PASS
        }
    }
}