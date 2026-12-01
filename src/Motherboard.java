public class Motherboard extends Part{
    private String socket;

    @Override
    public String getDetails(){
        return getName() + " | $"+ getPrice() + " | "+ getSocket();


    }

    public Motherboard(String name, double price,String socket){

        super(name, price);

        this.socket = socket;


    }
    public String getSocket(){
        return socket;
    }




}
