public class Motherboard extends Part{
    private Socket socket;

    @Override
    public String getDetails(){
        return getName() + " | $"+ getPrice() + " | "+ getSocket();


    }

    public Motherboard(String name, double price,Socket socket){

        super(name, price);

        this.socket = socket;


    }
    public Socket getSocket(){
        return socket;
    }




}
