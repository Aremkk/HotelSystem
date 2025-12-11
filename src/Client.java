public class Client {
    private String name, surname, phoneNumber, mail;
    private Bill bill;

    public Client(String name, String surname, String phoneNumber, String mail, Bill bill){
        this.name = name;
        this.surname = surname;
        this.phoneNumber = phoneNumber;
        this.mail = mail;
        this.bill = bill;
    }

    public String getName(){
        return name;
    }
    public String getSurname(){
        return surname;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public String getMail(){
        return mail;
    }
    public Bill getBill(){
        return bill;
    }

    @Override
    public String toString(){
        return  name + ' ' +
                surname + ", " +
                phoneNumber + ", " +
                mail + '\n' +
                bill.toString();
    }
}
