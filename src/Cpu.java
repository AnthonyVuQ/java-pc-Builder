public class Cpu extends Part {

    private int watts;
    private String socket;
    @Override
    public String getDetails(){
        return getName() + " | $"+ getPrice() + " | "+ getSocket() +" | W"
                + getWatts();


    }




    public Cpu(String name, double price, int watts, String socket ) {
        super(name, price);
        this.socket = socket;
        this.watts = watts;

    }

    public int getWatts() {
       return watts;
    }

    public String getSocket() {
        return socket;

    }
}




