public class Cpu extends Part {

    private int watts;
    private Socket socket;
    @Override
    public String getDetails(){
        return getName() + " | $"+ getPrice() + " | " + getSocket() +" | "
                + getWatts() + "W";


    }




    public Cpu(String name, double price, Socket socket, int watts) {
        super(name, price);
        this.socket = socket;
        this.watts = watts;

    }

    public int getWatts() {
       return watts;
    }

    public Socket getSocket() {
        return socket;

    }
}




