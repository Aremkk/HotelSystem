public class ReservationResult {
    private Client client;
    private Hotel hotel;

    public ReservationResult(Client client, Hotel hotel){
        this.client = client;
        this.hotel = hotel;
    }

    public Client getClient(){
        return client;
    }
    public Hotel getHotel(){
        return hotel;
    }
}
