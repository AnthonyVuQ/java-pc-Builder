public class Psu extends Part {
   private int watts;
    @Override
    public String getDetails(){
        return getName() + " | $"+ getPrice()+ " | " + getWatts()+ "W";

    }
   public Psu(String name,double price,int watts){
        super(name,price);
        this.watts = watts;


    }

    public int getWatts() {
        return watts;
    }
}
