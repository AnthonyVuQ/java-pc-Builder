public class Gpu extends Part{
    private int watts;
    @Override
    public String getDetails(){
        return getName() + " | $"+ getPrice()+ " | " + getWatts()+ "W";
    }

    public Gpu(String name, double price,int watts){
        super(name, price);
        this.watts = watts;
    }
    public int getWatts(){
        return watts;
    }
}
