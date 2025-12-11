public class Bill {
    private final int amount;

    public Bill(int amount){
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной.");
        }
        this.amount = amount;
    }

    public int getAmount(){
        return amount;
    }

    @Override
    public String toString() {
        return "Сумма на счете: " + amount;
    }
}
