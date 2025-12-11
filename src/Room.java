public class Room {
    private int numberOfPeople;
    private int price;
    private boolean available;

    public Room(int numberOfPeople, int price, boolean available){
        this.numberOfPeople = numberOfPeople;
        this.price = price;
        this.available = available;
    }

    public int getNumberOfPeople(){
        return numberOfPeople;
    }
    public int getPrice(){
        return price;
    }
    public boolean isAvailable(){
        return available;
    }


    @Override
    public String toString(){
            return  "Количество человек: " + numberOfPeople + '\t' +
                    "Цена: " + price + '\t' +
                    "Доступность: " + available + '\t';
    }


}
