import java.util.ArrayList;

public class Hotel {
    private String name;
    private ArrayList<Room> listOfRooms;

    public Hotel(String name, ArrayList<Room> rooms) {
        this.name = name;
        this.listOfRooms = new ArrayList<>(rooms);
    }
    public Hotel(String name, Room... rooms) {
        this.name = name;
        this.listOfRooms = new ArrayList<>();

        for (Room r : rooms) {
            listOfRooms.add(r);
        }
    }

    public String getName(){
        return name;
    }
    public ArrayList<Room> getRooms(){
        return listOfRooms;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hotel: ").append(name).append("\n");
        sb.append("Rooms:\n");

        for (Room room : listOfRooms) {
            sb.append("  ").append(room).append("\n");
        }

        return sb.toString();
    }



}
