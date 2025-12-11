import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Client sergey = new Client("Сергей", "Пирков", "1488", "goida@mail.ru",new Bill(200));
        Client Danya = new Client("Даня", "Сосед", "228", "danya@mail.ru", new Bill(20));

        Hotel MRI6 = new Hotel("Daurskaya", new Room(1, 20, true), new Room(2, 40, true));
        Hotel cosm = new Hotel("Cosmos", new Room(3, 40, true), new Room(2, 30, false));

        ArrayList<Room> roomArrayList = MRI6.getRooms();

        Service srvices = new Service();

        ReservationResult resultOfReservation = srvices.reservation(MRI6, sergey, 2);
        //ReservationResult reservationResult = srvices.reservation(cosm, Danya, 3);

        Client changedSergey = resultOfReservation.getClient();
        Hotel changedMRI6 = resultOfReservation.getHotel();
        roomArrayList = changedMRI6.getRooms();
        print(" " + roomArrayList.get(1).toString() + "\n" + changedSergey.toString() + "\n\n" + sergey.toString() + "\n\n");


    }

    public static void print(String s){
        System.out.println(s);
    }
}