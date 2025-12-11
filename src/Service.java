import java.util.ArrayList;

public class Service {
    public Client payment(Client acc, int payment){
        if (payment <= 0) {
            throw new IllegalArgumentException("Сумма списания должна быть положительной.");
        }
        if(acc.getBill().getAmount() < payment){
            throw new IllegalArgumentException("Операция невозможна: на счете недостаточно средств");
        }

        return new Client(acc.getName(),acc.getSurname(),acc.getPhoneNumber(), acc.getMail(), new Bill(acc.getBill().getAmount() - payment));
    }

    public ReservationResult reservation(Hotel hotel, Client client, int amountOfPeop){
        ArrayList<Room> roomArrayList = hotel.getRooms();
        Client changedClient = client;
        boolean roomFound = false;

        for(int i = 0; i < roomArrayList.size(); i++){
            Room room = roomArrayList.get(i);

            if(room.getNumberOfPeople() == amountOfPeop && room.isAvailable()){
                changedClient = payment(client, room.getPrice());
                roomArrayList.set(i, new Room(room.getNumberOfPeople(), room.getPrice(), false));
                roomFound = true;
                break;
            }
        }

        if(!roomFound){
            throw new IllegalArgumentException("Нет подходящей свободной комнаты");
        }
        Hotel changedHotel = new Hotel(hotel.getName(), roomArrayList);
        return new ReservationResult(changedClient, changedHotel);
    }
}
